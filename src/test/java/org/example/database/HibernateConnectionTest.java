package org.example.database;

import org.hibernate.Session;
import org.junit.jupiter.api.Test;
import java.sql.SQLException;
import static org.junit.jupiter.api.Assertions.assertTrue;

class HibernateConnectionTest {

    @Test
    void shouldConnectToDatabase() throws SQLException {
        try (Session session =
                     HibernateUtil.getSessionFactory().openSession()) {

            session.doWork(connection ->
                    assertTrue(connection.isValid(2))
            );
        }
    }
}
