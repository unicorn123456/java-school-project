package ltu.fksyg.d0019n;

import java.util.Scanner;

public class Game {

    private Player player;
    private Scanner scanner;
    private boolean isGameRunning;
    private boolean hasWon = false;

    public Game() {
        this.scanner = new Scanner(System.in, "UTF-8");
        this.isGameRunning = true;
    }

    public void start() {
        setupGame();
        playGame();
        endGame();
    }

    private void setupGame() {
        // --- Skapa alla rum ---
        Room outside = new Room("Du står utanför en grotta. Det luktar svavel från öppningen.");
        Room entrance = new Room("Rummet är upplyst av några ljus som sitter på ett bord framför dig.");
        Room deadBodyRoom = new Room("Du ser en död kropp på golvet.");
        Room torchRoom = new Room("Du ser en brinnande fackla i rummets ena hörn och känner en motbjudande stank.");
        Room dampRoom = new Room("Du kommer in i ett fuktigt rum med vatten sipprandes längs den västra väggen.");
        Room spaciousCavern = new Room("Du kommer in i ett rymligt bergrum med en ljusstrimma sipprandes genom en spricka i den östra väggen.");
        Room treasureRoom = new Room("Du befinner dig i drakens håla.");
        Room exit = new Room("Du är vid grottans utgång.");

        // --- Skapa föremål ---
        Weapon sword = new Weapon("Svärd", "Du ser ett svärd på golvet", 2);
        Potion potion = new Potion("Hälsodryck", "Du ser en hälsodryck på golvet", 6);
        Key key = new Key("Nyckel", "Du ser en nyckel som ligger på golvet");
        
        // --- Skapa monster ---
        Beast beast = new Beast();
        Dragon dragon = new Dragon();

        // --- Placera föremål och monster i rum ---
        deadBodyRoom.setItem(sword);
        torchRoom.setMonster(beast);
        dampRoom.setItem(potion);
        spaciousCavern.setItem(key);
        treasureRoom.setMonster(dragon);

        // --- Skapa dörrar och koppla samman rummen ---
        // Använder "o" istället för "ö" för att undvika teckenkodningsproblem
        outside.addDoor("o", new Door(entrance));
        entrance.addDoor("n", new Door(deadBodyRoom));
        entrance.addDoor("s", new Door(spaciousCavern));
        deadBodyRoom.addDoor("s", new Door(entrance));
        deadBodyRoom.addDoor("o", new Door(torchRoom));
        torchRoom.addDoor("v", new Door(deadBodyRoom));
        torchRoom.addDoor("s", new Door(dampRoom));
        torchRoom.addDoor("o", new Door(exit));
        dampRoom.addDoor("n", new Door(torchRoom));
        dampRoom.addDoor("v", new Door(spaciousCavern));
        dampRoom.addDoor("o", new Door(treasureRoom, true)); // Låst dörr
        spaciousCavern.addDoor("n", new Door(entrance));
        spaciousCavern.addDoor("o", new Door(dampRoom));
        treasureRoom.addDoor("v", new Door(dampRoom)); // Dörr tillbaka från draken

        // --- Skapa spelare ---
        System.out.println("Välkommen till Dragon Treasure");
        System.out.print("Skriv ditt namn och tryck på [Enter] för att starta ett nytt spel... ");
        String playerName = scanner.nextLine();
        this.player = new Player(playerName, outside);
        System.out.println("Välkommen " + player.getName() + " till din skattjakt. Akta dig för draken!");
    }

    private void playGame() {
        while (isGameRunning && player.isAlive()) {
            Room currentRoom = player.getCurrentRoom();
            
            // Kolla efter monster när man kommer in i ett rum
            Monster monster = currentRoom.getMonster();
            if (monster != null && monster.isAlive()) {
                System.out.println("\n" + monster.getName() + " dyker upp!");
                doBattle(monster);
                if (!player.isAlive()) continue; // Gå vidare om spelaren dog
            }

            // Hantera vinstvillkor vid utgången
            if (currentRoom.getDescription().equals("Du är vid grottans utgång.")) {
                if (player.hasItemOfType(Treasure.class)) {
                    hasWon = true;
                }
                isGameRunning = false;
                continue;
            }
            
            currentRoom.doNarrative(player);
            String command = scanner.nextLine().toLowerCase();
            
            handleCommand(command, currentRoom);
        }
    }

    private void handleCommand(String command, Room currentRoom) {
        if (command.equals("p")) { // Plocka upp föremål
            Item item = currentRoom.getItem();
            if (item != null) {
                player.pickUpItem(item);
                currentRoom.setItem(null); // Ta bort föremålet från rummet
                System.out.println("Du tog upp " + item.getName().toLowerCase() + ".");
            } else {
                System.out.println("Det finns inget att plocka upp här.");
            }
        } else if (command.equals("d")) { // Drick hälsodryck
            Item item = player.getItemOfType(Potion.class);
            if (item != null) {
                Potion potion = (Potion) item;
                player.heal(potion.getHealingAmount());
                player.removeItem(potion);
                System.out.println("Du dricker hälsodrycken och återfår " + potion.getHealingAmount() + " hälsopoäng.");
            } else {
                System.out.println("Du har ingen hälsodryck att dricka.");
            }
        } else { // Navigering
            Door chosenDoor = currentRoom.getDoor(command);
            if (chosenDoor == null) {
                System.out.println("Du kan inte gå dit.");
            } else if (chosenDoor.isLocked() && !player.hasItemOfType(Key.class)) {
                System.out.println("Dörren är låst. Du behöver en nyckel.");
            } else {
                // Om det är första gången spelaren går in, skriv specialmeddelande
                if (player.getCurrentRoom().getDescription().startsWith("Du står utanför")) {
                    System.out.println("\nNär du går in i grottan kollapsar ingången bakom dig.");
                }
                player.setCurrentRoom(chosenDoor.getLeadsTo());
                System.out.println();
            }
        }
    }

    private void doBattle(Monster monster) {
        while (player.isAlive() && monster.isAlive()) {
            // Monster attackerar
            player.takeDamage(monster.getDamage());
            System.out.println(monster.getName() + " attackerar dig och gör " + monster.getDamage() + " skada. Du har " + player.getHealthPoints() + " HP kvar.");
            if (!player.isAlive()) break;

            // Spelare attackerar
            int playerDamage = player.getDamage();
            monster.takeDamage(playerDamage);
            System.out.println("Du attackerar " + monster.getName().toLowerCase() + " och gör " + playerDamage + " skada.");
        }

        if (player.isAlive()) {
            System.out.println("Du besegrar " + monster.getName().toLowerCase() + ".");
            if (monster instanceof Dragon) {
                // Draken släpper skatten
                Treasure treasure = new Treasure("Skatten", "Du ser en enorm skattkista");
                player.getCurrentRoom().setItem(treasure);
                System.out.println("Du besegrar draken och samlar skatten.");
            }
            System.out.println("Du har " + player.getHealthPoints() + " hälsopoäng kvar.");
        } else {
            System.out.println(monster.getName() + " besegrar dig. Spelet är över.");
        }
    }

    private void endGame() {
        if (hasWon) {
            System.out.println("\nDu lämnar grottan med skatten. Grattis, du vann!");
            DragonTreasure.main(null);
        } else if (!player.isAlive()) {
            System.out.println("Du dog i grottan. Bättre lycka nästa gång!");
        } else {
            System.out.println("Du lämnade grottan utan skatten. Grattis, du förlorade inte!");
        }
        scanner.close();
    }
}