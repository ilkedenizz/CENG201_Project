public class Task2Test {
    public static void main(String[] args) {
        SeatQueue seatQueue = new SeatQueue();
        long baseTime = System.currentTimeMillis();

        // 8 koltuk
        seatQueue.enqueue(new SeatRequest(201, "Interstellar", baseTime + 100));
        seatQueue.enqueue(new SeatRequest(202, "Inception", baseTime + 200));
        seatQueue.enqueue(new SeatRequest(203, "Interstellar", baseTime + 300));
        seatQueue.enqueue(new SeatRequest(204, "The Dark Knight", baseTime + 400));
        seatQueue.enqueue(new SeatRequest(205, "Dune: Part Two", baseTime + 500));
        seatQueue.enqueue(new SeatRequest(206, "Interstellar", baseTime + 600));
        seatQueue.enqueue(new SeatRequest(207, "Oppenheimer", baseTime + 700));
        seatQueue.enqueue(new SeatRequest(208, "Inception", baseTime + 800));

        System.out.println("--- Initial Seat Waiting Queue (Size: " + seatQueue.size() + ") ---");
        seatQueue.printQueue();

        // ılk 3 cıktı
        System.out.println("\nProcessing 3 seat requests (FIFO)...");
        for (int i = 0; i < 3; i++) {
            SeatRequest processed = seatQueue.dequeue();
            System.out.println("Processed: " + processed);
        }

        // kalan kuyruk
        System.out.println("\n--- Remaining Seat Waiting Queue (Size: " + seatQueue.size() + ") ---");
        seatQueue.printQueue();
    }
}