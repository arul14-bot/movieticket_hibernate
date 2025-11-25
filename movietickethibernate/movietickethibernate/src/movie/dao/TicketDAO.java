package movie.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import movie.entity.Ticket;
import movie.util.HibernateUtil;

public class TicketDAO {

    public void saveTicket(Ticket ticket) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            session.persist(ticket);   // Hibernate 6 correct method
            tx.commit();
        }
    }

    public List<Ticket> getAllTickets() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from Ticket", Ticket.class).list();
        }
    }

    public void deleteTicket(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            Ticket t = session.get(Ticket.class, id);
            if (t != null) {
                session.remove(t);    // Hibernate 6 correct method
            }
            tx.commit();
        }
    }
}
