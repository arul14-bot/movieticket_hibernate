package movie.entity;

import jakarta.persistence.*;


@Entity
@Table(name = "movie_ticket")
public class Ticket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String customer_name;
    private String movie_name;
    private String show_time;
    private String seat_no;

    public Ticket() {}

    public Ticket(String customer_name, String movie_name, String show_time, String seat_no) {
        this.customer_name = customer_name;
        this.movie_name = movie_name;
        this.show_time = show_time;
        this.seat_no = seat_no;
    }

    public int getId() {
        return id;
    }

    public String getCustomer_name() {
        return customer_name;
    }

    public String getMovie_name() {
        return movie_name;
    }

    public String getShow_time() {
        return show_time;
    }

    public String getSeat_no() {
        return seat_no;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setCustomer_name(String customer_name) {
        this.customer_name = customer_name;
    }

    public void setMovie_name(String movie_name) {
        this.movie_name = movie_name;
    }

    public void setShow_time(String show_time) {
        this.show_time = show_time;
    }

    public void setSeat_no(String seat_no) {
        this.seat_no = seat_no;
    }
}
