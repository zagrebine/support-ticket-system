package org.example.dao;

import org.example.model.User;

public class UserDAOAdapter implements UserRepository {

    private final UserDAO userDAO;

    public UserDAOAdapter() {
        this.userDAO = new UserDAO();
    }

    @Override
    public boolean save(User user) {
        return userDAO.save(user);
    }

    @Override
    public User findByEmail(String email) {
        return userDAO.findByEmail(email);
    }

    @Override
    public boolean existsByEmail(String email) {
        return userDAO.existsByEmail(email);
    }

    @Override
    public User findById(Long id) {
        return userDAO.findById(id);
    }
}