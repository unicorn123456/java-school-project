package ltu.fksyg.d0019n;

/**
 * Door-klassen representerar en koppling mellan två rum.
 * En dörr kan vara låst eller olåst.
 */
public class Door {

    private Room leadsTo;
    private boolean isLocked;

    /**
     * Konstruktor för att skapa en olåst dörr.
     * @param leadsTo Rummet som dörren leder till.
     */
    public Door(Room leadsTo) {
        this(leadsTo, false); // Anropar den andra konstruktorn med isLocked = false
    }

    /**
     * Konstruktor för att skapa en dörr som kan vara låst eller olåst.
     * @param leadsTo Rummet som dörren leder till.
     * @param isLocked Sant om dörren är låst, annars falskt.
     */
    public Door(Room leadsTo, boolean isLocked) {
        this.leadsTo = leadsTo;
        this.isLocked = isLocked;
    }

    // --- Getters och Setters ---

    public Room getLeadsTo() {
        return leadsTo;
    }

    public void setLeadsTo(Room leadsTo) {
        this.leadsTo = leadsTo;
    }

    public boolean isLocked() {
        return isLocked;
    }

    public void setLocked(boolean locked) {
        isLocked = locked;
    }
}