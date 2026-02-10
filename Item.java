package ltu.fksyg.d0019n;

/**
 * Abstrakt basklass för alla föremål i spelet.
 * Används för att implementera polymorfism i spelarens inventarium.
 */
public abstract class Item {

    private String name;
    private String description;

    public Item(String name, String description) {
        this.name = name;
        this.description = description;
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }
}