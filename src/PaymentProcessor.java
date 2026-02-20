import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Collectors;

public class PaymentProcessor {
    private final List<Payment> payments = new ArrayList<>();

    public void addPayment(Payment payment) {
        payments.add(payment);
    }

    public List<Payment> getAllPayments() {
        return new ArrayList<>(payments);
    }

    public List<Payment> getPaymentsByStatus(PaymentStatus status) {
        return payments.stream()
                .filter(payment -> payment.getStatus() == status)
                .collect(Collectors.toList());
    }

    public List<Payment> getPaymentsSortedByAmountDesc() {
        return payments.stream()
                .sorted(Comparator.comparingDouble(Payment::getAmount).reversed())
                .collect(Collectors.toList());
    }

    public int getTotalNumberOfPayments() {
        return (int) payments.stream().count();
    }

    public double getTotalAmountOfSuccessfulPayments() {
        return payments.stream()
                .filter(payment -> payment.getStatus() == PaymentStatus.SUCCESS)
                .mapToDouble(Payment::getAmount)
                .sum();
    }

    public double getAverageAmountOfSuccessfulPayments() {
        return payments.stream()
                .filter(payment -> payment.getStatus() == PaymentStatus.SUCCESS)
                .mapToDouble(Payment::getAmount)
                .average()
                .orElse(0.0);
    }

    public void processPaymentsInParallel() {
        List<CompletableFuture<Void>> tasks = payments.stream()
                .map(payment -> CompletableFuture.runAsync(() -> processSinglePayment(payment)))
                .collect(Collectors.toList());

        CompletableFuture.allOf(tasks.toArray(new CompletableFuture[0])).join();
    }

    private void processSinglePayment(Payment payment) {
        if (payment.getStatus() != PaymentStatus.PENDING) {
            return;
        }

        try {
            Thread.sleep(ThreadLocalRandom.current().nextInt(150, 401));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            payment.setStatus(PaymentStatus.FAILED);
            return;
        }

        boolean success = ThreadLocalRandom.current().nextDouble() < 0.8;
        payment.setStatus(success ? PaymentStatus.SUCCESS : PaymentStatus.FAILED);
    }
}
