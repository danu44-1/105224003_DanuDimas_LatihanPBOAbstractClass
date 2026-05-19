public class PaymentService {
    public void processPayment(Payment payment) {
        System.out.println("Memproses pembayaran dengan ID: " + payment.getPaymentId());
        System.out.println("Total tagihan yang harus dibayar: Rp" + payment.getTotalAmount());
        
        // Mengubah status pembayaran pada object target
        payment.setPaymentStatus("Paid");
        System.out.println("Pembayaran Berhasil! Status saat ini: " + payment.getPaymentStatus());
    }
}