package ltu.fksyg.d0019n;

import java.util.HashMap;
import java.util.Map;

public class Room {

    private String description;
    private Map<String, Door> doors;
    private Monster monster;
    private Item item;

    public Room(String description) {
        this.description = description;
        this.doors = new HashMap<>();
        this.monster = null;
        this.item = null;
    }

    public void addDoor(String direction, Door door) {
        doors.put(direction, door);
    }

    public Door getDoor(String direction) {
        return doors.get(direction);
    }
    
    /**
     * Skriver ut rummets beskrivning och information om dörrar, föremål och monster.
     * @param player Spelaren, behövs för att kolla om spelaren har nyckel.
     */
    public void doNarrative(Player player) {
        System.out.println(description);
        
        // Visa föremål om det finns ett
        if (item != null) {
            System.out.println(item.getDescription() + ", du kan ta upp det [p]");
        }
        
        // Visa dörrar
        for (Map.Entry<String, Door> entry : doors.entrySet()) {
            String directionKey = entry.getKey();
            Door door = entry.getValue();
            String directionText = getDirectionAsText(directionKey);

            if (door.isLocked()) {
                if (player.hasItemOfType(Key.class)) {
                    System.out.println("Dörren mot " + directionText + " kan nu låsas upp [" + directionKey + "]");
                } else {
                    System.out.println("Du ser en låst dörr i " + directionText + ".");
                }
            } else {
                 if (description.startsWith("Du står utanför")) {
                    System.out.println("Grottöppningen är " + directionText + ". Skriv \"" + directionKey + "\" och tryck på [Enter] för att komma in i grottan");
                 } else if (this.monster == null && nameMatches(this.monster, "En arg drake")) {
                     // Specialfall efter drakstrid
                     System.out.println("Du kan gå " + directionText + " [" + directionKey + "]");
                 } else if (nameMatches(this.monster, "Ett odjur")) {
                     // Specialfall efter odjursstrid
                     if (directionKey.equals("o")) {
                         System.out.println("Du ser en utgång i " + directionText + " [" + directionKey + "],");
                     } else {
                         System.out.println("Du kan gå " + directionText + " [" + directionKey + "]");
                     }
                 } else {
                    System.out.println("Du kan gå " + directionText + " [" + directionKey + "]");
                }
            }
        }

        // Efter att ha plockat upp en Potion, ge tipset att dricka den.
        if (player.hasItemOfType(Potion.class) && player.getHealthPoints() < 10) {
            System.out.println("Du har " + player.getHealthPoints() + " hälsopoäng kvar. Kan vara en bra idé att dricka den där hälsodrycken [d]");
        }
    }
    
    private boolean nameMatches(Monster m, String name) {
        return m != null && m.getName().equals(name);
    }

    private String getDirectionAsText(String key) {
        switch (key) {
            case "n": return "norrut";
            case "s": return "söderut";
            case "o": return "österut";
            case "v": return "västerut";
            default: return "okänd riktning";
        }
    }

    // --- Getters och Setters ---
    public String getDescription() { return description; }
    public Monster getMonster() { return monster; }
    public void setMonster(Monster monster) { this.monster = monster; }
    public Item getItem() { return item; }
    public void setItem(Item item) { this.item = item; }
}