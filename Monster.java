public class Monster extends DamageableObject {
    private int ThreatLevel;
    private String Color;

    public Monster(String name, int posX, int posY, int maxHealth, int threatLevel, String color) {
        super(name, posX, posY, maxHealth);
        this.ThreatLevel = threatLevel;
        this.Color = color;
    }

    public String MakeNoise() {
        return Name + " growls fiercely!";
    }

    public void OnKilled() {
        System.out.println("Monster " + Name + " has been slain!");
        System.out.println(Name + " drops loot!");
        Despawn();
    }
}