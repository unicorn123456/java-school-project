package ltu.fksyg.d0019n;

public class Potion extends Item {
    private int healingAmount;

    public Potion(String name, String description, int healingAmount) {
        super(name, description);
        this.healingAmount = healingAmount;
    }

    public int getHealingAmount() {
        return healingAmount;
    }
}