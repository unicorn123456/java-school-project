# Dragon Treasure - Del 2

Detta projekt är en implementation av den andra delen av examinationsuppgiften "Dragon Treasure". Spelet har utökats från Del 1 med stridssystem, föremål, monster och tillämpning av arv och polymorfism.

## Projektstruktur

Projektet består av följande klasser:

- **Main.java**: Startpunkten för programmet.
- **Game.java**: Spelets huvudmotor. Hanterar spellogik, strider, kommandon och skapandet av spelvärlden.
- **Player.java**: Representerar spelaren, nu med hälsopoäng, skada och ett inventarium för föremål.
- **Room.java**: Representerar ett rum, kan nu innehålla ett `Monster` och ett `Item`.
- **Door.java**: Representerar en koppling mellan två rum.

### Arv och Polymorfism

- **Abstrakta klasser:**
  - `Item`: Basklass för alla föremål.
  - `Monster`: Basklass för alla monster.

- **Subklasser till `Item`:**
  - `Weapon`: Ett vapen som ökar spelarens skada.
  - `Potion`: En dryck som återställer hälsa.
  - `Key`: En nyckel som låser upp dörrar.
  - `Treasure`: Skatten som är målet med spelet.

- **Subklasser till `Monster`:**
  - `Beast`: Ett vanligt "odjur".
  - `Dragon`: Den slutgiltiga bossen.

Spelarens inventarium är en `ArrayList<Item>`, vilket gör att olika typer av föremål kan hanteras på ett enhetligt sätt (polymorfism).

## Antaganden

Följande antaganden har gjorts under utvecklingen:

1.  **Hårdkodad karta**: Hela spelvärlden är hårdkodad i `Game.setupGame()` för att fokusera på programlogiken.
2.  **Tecken för navigering**: På grund av teckenkodningsproblem i terminalen har väderstrecket "österut" implementerats med kommandot **`o`** istället för `ö` för att garantera kompatibilitet.
3.  **Enkel strid**: Stridssystemet är turordningsbaserat och startar automatiskt när spelaren går in i ett rum med ett levande monster.
4.  **Enstaka föremål/monster per rum**: För att hålla logiken enkel kan ett rum endast innehålla max ett föremål och ett monster samtidigt.
5.  **Vapenskada**: Ett `Weapon` (svärd) sätter spelarens skada till ett fast värde (2), snarare än att addera till grundskadan. Detta matchar körexemplet.
6.  **Skatten**: Skatten (`Treasure`) är inte i drakens rum från början, utan skapas och placeras i rummet efter att draken har besegrats. Detta är en tolkning av "Du besegrar draken och samlar skatten."
7.  **Förlustvillkor**: Spelet avslutas om spelarens HP når 0 eller mindre.
8.  **Vinstvillkor**: För att vinna måste spelaren ha `Treasure`-föremålet i sitt inventarium när hen når utgången.
