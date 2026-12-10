package org.example.database;

import org.example.model.User;
import org.example.model.Ticket;
import org.example.model.Message;
import org.hibernate.SessionFactory;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.boot.MetadataSources;

import java.util.HashMap;
import java.util.Map;

public class HibernateUtil {

    private static final SessionFactory SESSION_FACTORY =
            buildSessionFactory();

    private static SessionFactory buildSessionFactory() {
        String password = System.getenv("DB_PASSWORD");

        if (password == null || password.isBlank()) {
            throw new IllegalStateException(
                    "Не задан пароль базы данных DB_PASSWORD"
            );
        }

        Map<String, Object> settings = new HashMap<>();

        settings.put(
                "hibernate.connection.driver_class",
                "org.postgresql.Driver"
        );
        settings.put(
                "hibernate.connection.url",
                "jdbc:postgresql://localhost:5433/support_ticket_system"
        );
        settings.put("hibernate.connection.username", "support_adm");
        settings.put("hibernate.connection.password", password);

        settings.put("hibernate.hbm2ddl.auto", "validate");
        settings.put("hibernate.show_sql", "false");
        settings.put("hibernate.format_sql", "true");

        StandardServiceRegistry registry =
                new StandardServiceRegistryBuilder()
                        .applySettings(settings)
                        .build();

        try {
            return new MetadataSources(registry)
                    .addAnnotatedClass(User.class)
                    .addAnnotatedClass(Ticket.class)
                    .addAnnotatedClass(Message.class)
                    .buildMetadata()
                    .buildSessionFactory();

        } catch (Exception e) {
            StandardServiceRegistryBuilder.destroy(registry);
            throw new ExceptionInInitializerError(e);
        }
    }

    public static SessionFactory getSessionFactory() {
        return SESSION_FACTORY;
    }

    public static void shutdown() {
        if (SESSION_FACTORY != null) {
            SESSION_FACTORY.close();
        }
    }
}
