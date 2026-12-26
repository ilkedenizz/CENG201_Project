
package cinema;

public class Task4Test {
    public static void main(String[] args) {

        CinemaSystem cinema = new CinemaSystem();
        long time = System.currentTimeMillis();
//add 10 bılet
        cinema.addTicket(new Ticket(101, "Almina Saritas", "Interstellar", "A12", "19:30"));
        cinema.addTicket(new Ticket(102, "Samet Durgun", "Inception", "B05", "21:00"));
        cinema.addTicket(new Ticket(103, "Ilke Karakas", "The Dark Knight", "A13", "18:00"));
        cinema.addTicket(new Ticket(104, "Esma Dogan", "Dune: Part Two", "C08", "22:15"));
        cinema.addTicket(new Ticket(105, "Nilsu Yildiz", "Oppenheimer", "D01", "14:30"));
        cinema.addTicket(new Ticket(106, "Carlos Sainz", "Interstellar", "E04", "19:30"));
        cinema.addTicket(new Ticket(107, "Alexander Albon", "Inception", "F09", "16:45"));
        cinema.addTicket(new Ticket(108, "Eren Yeager", "Avatar", "B11", "13:00"));
        cinema.addTicket(new Ticket(109, "Appledelhi Siniz Hesap Lütfen", "Tenet", "C03", "20:15"));
        cinema.addTicket(new Ticket(110, "Pranpriya Manobal", "Dune: Part Two", "A01", "15:20"));

        cinema.addSeatRequest(new SeatRequest(201, "Interstellar", time + 100));
        cinema.addSeatRequest(new SeatRequest(202, "Inception", time + 200));
        cinema.addSeatRequest(new SeatRequest(203, "Oppenheimer", time + 300));
        cinema.addSeatRequest(new SeatRequest(204, "Dune: Part Two", time + 400));
        cinema.addSeatRequest(new SeatRequest(205, "The Dark Knight", time + 500));

        cinema.addCancellationRecord(new CancellationRecord(301, "Peter Parker", time + 150));
        cinema.addCancellationRecord(new CancellationRecord(302, "Gwen Stacy", time + 250));

        for (int i = 0; i < 4; i++) {
            cinema.processWaitingCustomer();
        }

        cinema.printSystemState();
        cinema.sortTicketsByShowTime();
    }
}
