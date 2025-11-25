package movie.main;

import java.util.Scanner;
import movie.service.TicketService;

public class MainApp {

    public static void main(String[] args) {

        TicketService service = new TicketService();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== MOVIE TICKET BOOKING ===");
            System.out.println("1. Book Ticket");
            System.out.println("2. View Tickets");
            System.out.println("3. Cancel Ticket");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {
                case 1:
                    System.out.print("Enter Customer Name: ");
                    String c = sc.nextLine();
                    System.out.print("Enter Movie Name: ");
                    String m = sc.nextLine();
                    System.out.print("Enter Show Time: ");
                    String t = sc.nextLine();
                    System.out.print("Enter Seat No: ");
                    String s = sc.nextLine();
                    service.bookTicket(c, m, t, s);
                    break;

                case 2:
                    service.viewTickets();
                    break;

                case 3:
                    System.out.print("Enter Ticket ID to delete: ");
                    int id = sc.nextInt();
                    service.cancelTicket(id);
                    break;

                case 4:
                    System.out.println("Thank you! 🎬");
                    System.exit(0);
            }
        }
    }
}
