package org.example.service;

import org.example.dao.HibernateUserRepository;
import org.example.dao.UserRepository;
import org.example.model.User;
import org.mindrot.jbcrypt.BCrypt;

public class AuthService {

    private final UserRepository userDAO;

    public AuthService() {
        this(new HibernateUserRepository());
    }

    public AuthService(UserRepository userDAO) {
        this.userDAO = userDAO;
    }

    public User register(String email, String password) {
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("Введите email");
        }

        if (password == null || password.length() < 8) {
            throw new IllegalArgumentException(
                    "Пароль должен содержать минимум 8 символов"
            );
        }

        email = email.trim().toLowerCase();

        if (userDAO.existsByEmail(email)) {
            throw new IllegalArgumentException(
                    "Пользователь с таким email уже существует"
            );
        }

        String passwordHash = BCrypt.hashpw(
                password,
                BCrypt.gensalt(12)
        );

        User user = new User(email, passwordHash, "USER");

        if (!userDAO.save(user)) {
            throw new IllegalStateException(
                    "Не удалось зарегистрировать пользователя"
            );
        }

        return userDAO.findByEmail(email);
    }

    public User login(String email, String password) {
        if (email == null || password == null) {
            return null;
        }

        User user = userDAO.findByEmail(email.trim().toLowerCase());

        if (user == null) {
            return null;
        }

        return BCrypt.checkpw(password, user.getPasswordHash())
                ? user : null;
    }
}
