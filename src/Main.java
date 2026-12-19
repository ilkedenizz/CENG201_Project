public class Main {
    public static void main(String[] args) {
        CinemaSystem cinema = new CinemaSystem();
        long baseTime = System.currentTimeMillis();

        // add 10 bılet
        cinema.addTicket(new Ticket(101, "Almina Saritas", "Interstellar", "A12", "19:30"));
        cinema.addTicket(new Ticket(102, "Samet Durgun", "Inception", "B05", "21:00"));
        cinema.addTicket(new Ticket(103, "Ilke Karakas", "The Dark Knight", "A13", "18:00"));
        cinema.addTicket(new Ticket(104, "Esma Dogan", "Dune: Part Two", "C08", "22:15"));
        cinema.addTicket(new Ticket(105, "Nilsu Yildiz", "Oppenheimer", "D01", "14:30"));
        cinema.addTicket(new Ticket(106, "Kerem Yilmaz", "Interstellar", "E04", "19:30"));
        cinema.addTicket(new Ticket(107, "Defne Kaya", "Inception", "F09", "16:45"));
        cinema.addTicket(new Ticket(108, "Burak Demir", "Avatar", "B11", "13:00"));
        cinema.addTicket(new Ticket(109, "Selin Aydin", "Tenet", "C03", "20:15"));
        cinema.addTicket(new Ticket(110, "Emre Celik", "Dune: Part Two", "A01", "15:20"));

        //add 5 talep
        cinema.addSeatRequest(new SeatRequest(201, "Interstellar", baseTime + 100));
        cinema.addSeatRequest(new SeatRequest(202, "Inception", baseTime + 200));
        cinema.addSeatRequest(new SeatRequest(203, "Oppenheimer", baseTime + 300));
        cinema.addSeatRequest(new SeatRequest(204, "Dune: Part Two", baseTime + 400));
        cinema.addSeatRequest(new SeatRequest(205, "The Dark Knight", baseTime + 500));

        // add 2 ıptal
        cinema.addCancellationRecord(new CancellationRecord(301, "Mert Oz", baseTime + 150));
        cinema.addCancellationRecord(new CancellationRecord(302, "Zeynep Arslan", baseTime + 250));

        // add 4 musterı
        System.out.println("--- Processing 4 Seat Requests ---");
        for (int i = 0; i < 4; i++) {
            cinema.processWaitingCustomer();
        }

        // son durum
        cinema.printSystemState();

        // sıralama
        cinema.sortAndPrintTicketsByShowTime();
    }
}