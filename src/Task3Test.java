public class Task3Test {
    public static void main(String[] args) {
        CancellationStack cancellationStack = new CancellationStack();
        long baseTime = System.currentTimeMillis();

        // 5 ıptal
        cancellationStack.push(new CancellationRecord(301, "Almina Saritas", baseTime + 100));
        cancellationStack.push(new CancellationRecord(302, "Samet Durgun", baseTime + 200));
        cancellationStack.push(new CancellationRecord(303, "Ilke Karakas", baseTime + 300));
        cancellationStack.push(new CancellationRecord(304, "Esma Dogan", baseTime + 400));
        cancellationStack.push(new CancellationRecord(305, "Nilsu Yildiz", baseTime + 500));

        System.out.println("--- Initial Cancellation Stack (Top to Bottom) ---");
        cancellationStack.printStack();

        // kontrol peek
        System.out.println("\nMost recent cancellation (peek): " + cancellationStack.peek());

        // lıfo
        System.out.println("\nPopping 2 cancellation records...");
        System.out.println("Popped: " + cancellationStack.pop());
        System.out.println("Popped: " + cancellationStack.pop());

        // kalan stack
        System.out.println("\n--- Remaining Cancellation Stack ---");
        cancellationStack.printStack();
    }
}