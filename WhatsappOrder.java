public class WhatsappOrder extends Order {

    public WhatsappOrder(String orderDate) {
        super(orderDate);
    }

    public void confirmOrder() {
        System.out.println("Whatsapp order telah dikonfirmasi pada " + orderDate);
    }

    public void printDetails() {
        System.out.println("---- ORDER WHATSAPP ----");
        confirmOrder();
        System.out.println();
    }
}