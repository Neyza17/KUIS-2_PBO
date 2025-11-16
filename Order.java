public abstract class Order {
    protected String orderDate;

    public Order(String orderDate) {
        this.orderDate = orderDate;
    }

    public abstract void confirmOrder();
    public abstract void printDetails();
}