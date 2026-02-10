package ltu.fksyg.d0019n;

/**
 * Abstrakt basklass för alla monster i spelet.
 */
public abstract class Monster {
    private String name;
    private int healthPoints;
    private int damage;

    public Monster(String name, int healthPoints, int damage) {
        this.name = name;
        this.healthPoints = healthPoints;
        this.damage = damage;
    }

    public void takeDamage(int amount) {
        this.healthPoints -= amount;
    }

    public boolean isAlive() {
        return this.healthPoints > 0;
    }

    // Getters
    public String getName() {
        return name;
    }

    public int getHealthPoints() {
        return healthPoints;
    }

    public int getDamage() {
        return damage;
    }
}