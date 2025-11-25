package movie.service;

import java.util.List;
import movie.dao.TicketDAO;
import movie.entity.Ticket;

public class TicketService {

    private TicketDAO dao = new TicketDAO();

    // Overloaded method for MainApp (4 String arguments)
    public void bookTicket(String cname, String mname, String time, String seat) {
        Ticket t = new Ticket(cname, mname, time, seat);
        dao.saveTicket(t);
        System.out.println("🎟 Ticket booked successfully!");
    }

    public void bookTicket(Ticket ticket) {
        dao.saveTicket(ticket);
        System.out.println("🎟 Ticket booked successfully!");
    }

    public void viewTickets() {
        List<Ticket> list = dao.getAllTickets();
        for (Ticket t : list) {
            System.out.println(
                    t.getId() + " | " +
                    t.getCustomer_name() + " | " +
                    t.getMovie_name() + " | " +
                    t.getShow_time() + " | " +
                    t.getSeat_no()
            );
        }
    }

    public void cancelTicket(int id) {
        dao.deleteTicket(id);
        System.out.println("❌ Ticket cancelled.");
    }
}
