public class Player extends DamageableObject {
    private int Score;
    private int LivesRemaining;

    public Player(String name, int posX, int posY, int maxHealth, int lives) {
        super(name, posX, posY, maxHealth);
        this.Score = 0;
        this.LivesRemaining = lives;
    }

    public void OnKilled() {
        LivesRemaining--;
        System.out.println("Player " + Name + " died! Lives remaining : " + LivesRemaining);
        if (LivesRemaining > 0) {
            Health = MaxHealth;
            System.out.println("Respawning " + Name + "...");
        } else {
            System.out.println(Name + " has no lives left. Game Over.");
            Despawn();
        }
    }
}