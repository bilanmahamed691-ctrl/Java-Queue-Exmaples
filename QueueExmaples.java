public class QueueExamples {
    public static void main(String[] args) {

        // Example 1: Printer Queue
        System.out.println("===== Printer Queue =====");

        Queue<String> printer = new LinkedList<>();

        printer.add("Report.pdf");
        printer.add("Notes.docx");
        printer.add("Photo.png");

        System.out.println("Jobs waiting: " + printer);
        System.out.println("Next to print: " + printer.peek());
        System.out.println("Printing: " + printer.remove());
        System.out.println("Jobs left: " + printer.size());
        System.out.println("Queue now: " + printer);


        // Example 2: WhatsApp Offline Messages
        System.out.println("\n===== WhatsApp Messages =====");

        Queue<String> messages = new LinkedList<>();

        messages.offer("Salaam!");
        messages.offer("Are you coming to class?");
        messages.offer("The lab starts at 10.");

        System.out.println("Messages waiting: " + messages.size());

        String msg;
        while ((msg = messages.poll()) != null) {
            System.out.println("Delivered: " + msg);
        }

        System.out.println("Is the queue empty? " + messages.isEmpty());


        // Example 3: Queue of Numbers
        System.out.println("\n===== Queue of Numbers =====");

        Queue<Integer> numbers = new LinkedList<>();

        numbers.add(5);
        numbers.add(10);
        numbers.add(15);
        numbers.add(20);

        System.out.println("Queue: " + numbers);

        int a = numbers.remove();
        int b = numbers.remove();

        System.out.println("Removed: " + a + " and " + b);

        numbers.add(25);

        System.out.println("Queue: " + numbers);

        int sum = 0;

        while (!numbers.isEmpty()) {
            sum += numbers.remove();
        }

        System.out.println("Sum of remaining: " + sum);


        // Example 4: Clinic Patients
        System.out.println("\n===== Clinic Patients =====");

        Queue<String> patients = new LinkedList<>();

        patients.add("Farah");
        patients.add("Sahra");

        for (int i = 1; i <= 3; i++) {
            if (!patients.isEmpty()) {
                System.out.println("Doctor sees: " + patients.remove());
            } else {
                System.out.println("No patients waiting.");
            }
        }

        System.out.println("peek(): " + patients.peek());
        System.out.println("poll(): " + patients.poll());
    }
}
