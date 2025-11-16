public class Main {
    public static void main(String[] args) {
        Player p = new Player("Hero", 10, 5, 100, 3);
        Monster m = new Monster("Goblin", 3, 
                                7, 50, 2, "Green");

        System.out.println(m.MakeNoise());

        System.out.println("\n--- Combat Demo ---");
        p.TakeDamage(30);        
        m.TakeDamage(20);        
        m.TakeDamage(40);        

        System.out.println("\n--- Player Dies ---");
        p.TakeDamage(120);       
        p.TakeDamage(150);       
        p.TakeDamage(200);       
    }
}