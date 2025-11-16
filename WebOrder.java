public class WebOrder extends Order implements iTrackable {

    public WebOrder(String orderDate) {
        super(orderDate);
    }

    public void confirmOrder() {
        System.out.println("WebOrder dikonfirmasi secara online pada " + orderDate);
    }

    public void trackStatus() {
        System.out.println("Status WebOrder dapat dilacak melalui portal web.");
    }

    public void printDetails() {
        System.out.println("---- ORDER WEB ----");
        confirmOrder();
        trackStatus();
        System.out.println();
    }
}