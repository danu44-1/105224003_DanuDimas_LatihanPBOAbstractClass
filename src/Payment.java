import java.util.ArrayList;
import java.util.List;

public class Payment {
    private String paymentId;
    private String paymentDate;
    private double totalAmount;
    private String paymentStatus;
    private List<PaymentDetail> details; // Composition

    public Payment(String paymentId, String paymentDate) {
        this.paymentId = paymentId;
        this.paymentDate = paymentDate;
        this.paymentStatus = "Unpaid";
        this.details = new ArrayList<>();
        this.totalAmount = 0.0;
    }

    public void addPaymentDetail(PaymentDetail detail) {
        this.details.add(detail);
        calculateTotal();
    }

    public void calculateTotal() {
        this.totalAmount = 0.0;
        for (PaymentDetail detail : details) {
            this.totalAmount += detail.getAmount();
        }
    }

    // Getter dan Setter
    public String getPaymentId() { 
        return paymentId; 
    }

    public String getPaymentDate() {
        return paymentDate; 
    }

    public double getTotalAmount() {
        return totalAmount; 
    }

    public String getPaymentStatus() {
        return paymentStatus; 
    }

    public void setPaymentStatus(String paymentStatus) { 
        this.paymentStatus = paymentStatus; 
    }

    public List<PaymentDetail> getDetails() {
        return details; 
    }
}