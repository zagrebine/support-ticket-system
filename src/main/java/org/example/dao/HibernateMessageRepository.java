package org.example.dao;

import org.example.database.HibernateUtil;
import org.example.model.Message;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class HibernateMessageRepository implements MessageRepository {

    @Override
    public boolean save(Message message) {
        Transaction transaction = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.persist(message);
            transaction.commit();
            return true;
        } catch (RuntimeException e) {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }
            System.err.println("Ошибка сохранения сообщения: " + e.getMessage());
            return false;
        }
    }

    @Override
    public List<Message> findByTicketId(Long ticketId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                            "FROM Message m WHERE m.ticketId = :ticketId ORDER BY m.createdAt ASC",
                            Message.class
                    )
                    .setParameter("ticketId", ticketId)
                    .getResultList();
        }
    }

    @Override
    public boolean delete(Long messageId) {
        Transaction transaction = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();

            int deleted = session.createMutationQuery(
                            "DELETE FROM Message m WHERE m.id = :id"
                    )
                    .setParameter("id", messageId)
                    .executeUpdate();

            transaction.commit();
            return deleted > 0;
        } catch (RuntimeException e) {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }
            System.err.println("Ошибка удаления сообщения: " + e.getMessage());
            return false;
        }
    }
}
