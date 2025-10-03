package assignment;
import java.time.LocalDate;

public class Payment {
    private int paymentId;
    private RentInvoice invoice;
    private double amountPaid;
    private LocalDate paymentDate;

    public Payment(int paymentId, RentInvoice invoice, double amountPaid, LocalDate paymentDate) {
        this.paymentId = paymentId;
        this.invoice = invoice;
        this.amountPaid = amountPaid;
        this.paymentDate = paymentDate;
        this.invoice.markPaid();
    }

    @Override
    public String toString() {
        return "Payment ID: " + paymentId + ", Invoice ID: " + invoice +
                ", Amount: " + amountPaid + ", Date: " + paymentDate;
    }
}

