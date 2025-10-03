package assignment;
import java.time.LocalDate;

public class RentInvoice {
    private int invoiceId;
    private Lease lease;
    private LocalDate dueDate;
    private double amount;
    private double penalty;
    private boolean paid;

    public RentInvoice(int invoiceId, Lease lease, LocalDate dueDate) {
        this.invoiceId = invoiceId;
        this.lease = lease;
        this.dueDate = dueDate;
        this.amount = lease.getMonthlyRent();
        this.penalty = 0.0;
        this.paid = false;
    }

    public void addPenalty(double penalty) {
        this.penalty += penalty;
    }

    public void markPaid() {
        this.paid = true;
    }

    @Override
    public String toString() {
        return "Invoice ID: " + invoiceId + ", Lease ID: " + lease.getLeaseId() +
                ", Due Date: " + dueDate + ", Rent: " + amount +
                ", Penalty: " + penalty + ", Total: " + (amount + penalty) +
                ", Paid: " + (paid ? "Yes" : "No");
    }
}
