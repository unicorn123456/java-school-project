# Dragon Treasure - Del 1

Detta projekt är en implementation av den första delen av examinationsuppgiften "Dragon Treasure". Fokus ligger på att skapa en spelvärld med rum och navigering med hjälp av objektorienterade principer i Java.

## Projektstruktur

Projektet består av följande klasser:

- **Main.java**: Startpunkten för programmet. Skapar ett `Game`-objekt och startar spelet.
- **Game.java**: Spelets huvudmotor. Hanterar spellogik, skapandet av kartan (`setupGame`) och huvudloopen som tar emot spelarens input (`playGame`).
- **Player.java**: Representerar spelaren. Håller reda på spelarens namn och nuvarande rum.
- **Room.java**: Representerar ett rum. Har en beskrivning och en `HashMap` med `Door`-objekt för att hantera utgångar.
- **Door.java**: Representerar en dörr som kopplar samman två rum. En dörr kan vara låst.
- **DragonTreasure.java**: En medföljande klass som skriver ut ASCII-konst när spelaren vinner.

## Antaganden

Följande antaganden har gjorts under utvecklingen:

1.  **Hårdkodad karta**: Hela spelvärlden (rum och deras kopplingar) är hårdkodad i `Game.setupGame()`-metoden. Detta är i enlighet med uppgiftens fokus på programlogik snarare än filhantering.
2.  **Låst dörr**: Körexemplet visar att spelaren försöker öppna en låst dörr och sedan "kikar genom nyckelhålet". För att implementera detta utan ett inventeringssystem har jag gjort så att när spelaren försöker gå genom en låst dörr, ändras spelarens `currentRoom` tillfälligt till "skattkammaren" för att trigga utskriften, men spelaren flyttas omedelbart tillbaka till föregående rum. Detta simulerar att man kikar in utan att faktiskt gå in.
3.  **Användarinput**: Spelet förväntar sig enstaka bokstäver för navigering (`n`, `s`, `ö`, `v`). All input görs om till gemener för att vara skiftlägesokänslig. Annan input resulterar i ett felmeddelande.
4.  **Spelets slut**: Spelet avslutas när spelaren når det specifika "exit"-rummet. Då skrivs ett vinstmeddelande och ASCII-konsten från `DragonTreasure.java` visas.
5.  **Exakt textmatchning**: Logiken för att visa specialmeddelanden (t.ex. "När du går in i grottan kollapsar ingången...") är delvis baserad på att matcha text från rumbeskrivningarna. Detta gjordes för att efterlikna körexemplet så nära som möjligt.

Antagande: Tecken för navigering.
På grund av teckenkodningsproblem i terminalen har väderstrecket "österut" implementerats med kommandot o istället för ö för att garantera kompatibilitet.