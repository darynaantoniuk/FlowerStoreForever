package ucu.apps.lab82.payment;

public class CreditCardPaymentStrategy implements PaymentStrategy {
    public String paymentMessage() {
        return "Payed with card";
    }
}
