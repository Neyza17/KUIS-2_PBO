public class MailOrder extends Order implements iTrackable {

    public MailOrder(String orderDate) {
        super(orderDate);
    }

    public void confirmOrder() {
        System.out.println("MailOrder telah dikonfirmasi pada " + orderDate);
    }

    public void trackStatus() {
        System.out.println("MailOrder sedang diproses melalui sistem pelacakan mail.");
    }

    public void printDetails() {
        System.out.println("---- ORDER MAIL ----");
        confirmOrder();
        trackStatus();
        System.out.println();
    }
}