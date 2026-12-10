package org.example.dao;

import org.example.database.HibernateUtil;
import org.example.model.Ticket;
import org.example.model.TicketStatus;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class HibernateTicketRepository implements TicketRepository {

    @Override
    public boolean save(Ticket ticket) {
        Transaction transaction = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.persist(ticket);
            transaction.commit();
            return true;
        } catch (RuntimeException e) {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }
            System.err.println("Ошибка сохранения заявки: " + e.getMessage());
            return false;
        }
    }

    @Override
    public Ticket findById(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Ticket.class, id);
        }
    }

    @Override
    public List<Ticket> findByCreatorId(Long creatorId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                            "FROM Ticket t WHERE t.creatorId = :creatorId ORDER BY t.createdAt DESC",
                            Ticket.class
                    )
                    .setParameter("creatorId", creatorId)
                    .getResultList();
        }
    }

    @Override
    public List<Ticket> findByAssigneeId(Long assigneeId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                            "FROM Ticket t WHERE t.assigneeId = :assigneeId ORDER BY t.createdAt DESC",
                            Ticket.class
                    )
                    .setParameter("assigneeId", assigneeId)
                    .getResultList();
        }
    }

    @Override
    public List<Ticket> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                    "FROM Ticket t ORDER BY t.createdAt DESC",
                    Ticket.class
            ).getResultList();
        }
    }

    @Override
    public boolean updateStatus(Long id, String status) {
        Transaction transaction = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();

            int updated = session.createMutationQuery(
                            "UPDATE Ticket t SET t.status = :status WHERE t.id = :id"
                    )
                    .setParameter("status", TicketStatus.fromString(status))
                    .setParameter("id", id)
                    .executeUpdate();

            transaction.commit();
            return updated > 0;
        } catch (RuntimeException e) {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }
            System.err.println("Ошибка обновления статуса: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean assignSupport(Long ticketId, Long supportId) {
        Transaction transaction = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();

            int updated = session.createMutationQuery(
                            "UPDATE Ticket t SET t.assigneeId = :supportId WHERE t.id = :ticketId"
                    )
                    .setParameter("supportId", supportId)
                    .setParameter("ticketId", ticketId)
                    .executeUpdate();

            transaction.commit();
            return updated > 0;
        } catch (RuntimeException e) {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }
            System.err.println("Ошибка назначения сотрудника: " + e.getMessage());
            return false;
        }
    }
}
