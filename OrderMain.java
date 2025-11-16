public class OrderMain {
    public static void main(String[] args) {

        MailOrder mail = new MailOrder("10-11-2025");
        WebOrder web = new WebOrder("11-11-2025");
        WhatsappOrder wa = new WhatsappOrder("12-11-2025");

        System.out.println("========== ORDER LIST ==========");

        mail.printDetails();
        web.printDetails();
        wa.printDetails();
    }
}