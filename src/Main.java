public class Main {
    public static void main(String[] args) {
        PaymentProcessor processor = new PaymentProcessor();

        Payment payment1 = new Payment("P-001", 150.0, "USD", PaymentStatus.PENDING);
        Payment payment2 = new Payment("P-002", 220.5, "USD", PaymentStatus.PENDING);
        Payment payment3 = new Payment("P-003", 99.99, "USD", PaymentStatus.FAILED);
        Payment payment4 = new Payment("P-004", 330.0, "USD", PaymentStatus.PENDING);

        processor.addPayment(payment1);
        processor.addPayment(payment2);
        processor.addPayment(payment3);
        processor.addPayment(payment4);

        System.out.println("All payments:");
        for (Payment payment : processor.getAllPayments()) {
            System.out.println(payment);
        }

        processor.processPaymentsInParallel();

        System.out.println("\nAfter parallel processing:");
        for (Payment payment : processor.getAllPayments()) {
            System.out.println(payment);
        }

        System.out.println("\nSuccessful payments:");
        for (Payment payment : processor.getPaymentsByStatus(PaymentStatus.SUCCESS)) {
            System.out.println(payment);
        }

        System.out.println("\nPayments sorted by amount (desc):");
        for (Payment payment : processor.getPaymentsSortedByAmountDesc()) {
            System.out.println(payment);
        }

        System.out.println("\nStatistics:");
        System.out.println("Total number of payments: " + processor.getTotalNumberOfPayments());
        System.out.println("Total amount of successful payments: " + processor.getTotalAmountOfSuccessfulPayments());
        System.out.println("Average amount of successful payments: " + processor.getAverageAmountOfSuccessfulPayments());
    }
}
