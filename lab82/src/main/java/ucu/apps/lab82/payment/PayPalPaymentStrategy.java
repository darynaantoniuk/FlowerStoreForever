package ucu.apps.lab82.payment;

public class PayPalPaymentStrategy implements PaymentStrategy {
    public String paymentMessage() {
        return "Payed with PayPal";
    }
}
