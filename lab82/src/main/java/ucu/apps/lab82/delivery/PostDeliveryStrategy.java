package ucu.apps.lab82.delivery;

public class PostDeliveryStrategy implements Delivery {
    public String getDeliveryNotification() {
        return "Delivery with simple Post";
    }

}
