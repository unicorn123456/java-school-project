package ltu.fksyg.d0019n;

import java.util.ArrayList;
import java.util.List;

public class Player {

    private String name;
    private int healthPoints;
    private Room currentRoom;
    private List<Item> inventory;

    public Player(String name, Room startingRoom) {
        this.name = name;
        this.currentRoom = startingRoom;
        this.healthPoints = 10; // Start HP enligt spec
        this.inventory = new ArrayList<>();
    }

    public void takeDamage(int amount) {
        this.healthPoints -= amount;
    }
    
    public void heal(int amount) {
        this.healthPoints += amount;
        if (this.healthPoints > 10) { // Kan inte ha mer än max HP
            this.healthPoints = 10;
        }
    }

    public boolean isAlive() {
        return this.healthPoints > 0;
    }

    public int getDamage() {
        int baseDamage = 1; // Skada utan vapen
        for (Item item : inventory) {
            if (item instanceof Weapon) {
                // Returnerar vapnets skada direkt. Enligt exemplet ersätter svärdet grundskadan.
                return ((Weapon) item).getDamage();
            }
        }
        return baseDamage;
    }

    public void pickUpItem(Item item) {
        inventory.add(item);
    }
    
    public void removeItem(Item item) {
        inventory.remove(item);
    }

    public boolean hasItemOfType(Class<?> itemType) {
        for (Item item : inventory) {
            if (itemType.isInstance(item)) {
                return true;
            }
        }
        return false;
    }
    
    public Item getItemOfType(Class<?> itemType) {
        for (Item item : inventory) {
            if (itemType.isInstance(item)) {
                return item;
            }
        }
        return null;
    }

    // --- Getters och Setters ---
    public String getName() {
        return name;
    }
    
    public int getHealthPoints() {
        return healthPoints;
    }

    public Room getCurrentRoom() {
        return currentRoom;
    }

    public void setCurrentRoom(Room currentRoom) {
        this.currentRoom = currentRoom;
    }
}