# ES04_Tamagotchi

## Versione Italiana

### Descrizione

Simulazione testuale di un Tamagotchi virtuale da accudire mantenendo in equilibrio sazietà e soddisfazione affettiva. L'utente crea un solo animaletto, ne imposta i valori iniziali e interagisce con lui scegliendo se dargli biscotti oppure carezze. Dopo ogni azione il programma aggiorna e mostra i parametri e verifica se il Tamagotchi è felice, triste oppure morto.

### Funzionamento del programma

- All'avvio viene richiesto il nome del Tamagotchi, il valore iniziale della soddisfazione affettiva e quello della sazietà. Entrambi i valori iniziali devono essere compresi tra 0 e 100.
- Il programma mostra le condizioni previste per felicità, tristezza e morte, quindi presenta il menu delle azioni: dare biscotti oppure dare carezze.
- Se si scelgono i biscotti, viene estratto casualmente un numero da 1 a 20. Ogni biscotto aumenta la sazietà del 10% del valore corrente; la sazietà viene limitata a 100. La soddisfazione diminuisce in base al numero di biscotti.
- Se si scelgono le carezze, viene estratto casualmente un numero da 1 a 20. La soddisfazione aumenta di tale quantità fino al massimo di 100, mentre la sazietà diminuisce in funzione delle carezze.
- Dopo ogni azione viene stampato lo stato aggiornato. Il Tamagotchi è considerato felice quando la soddisfazione è maggiore di 80 e la sazietà è compresa tra 70 e 90; è triste quando la soddisfazione è inferiore a 30, la sazietà è inferiore a 30 oppure supera 90.
- La simulazione termina quando la soddisfazione raggiunge 0, oppure la sazietà raggiunge 0 o 100. L'utente può anche scegliere l'uscita dal menu.

### Dati richiesti in input

Nome del Tamagotchi; soddisfazione affettiva e sazietà iniziali (0–100); scelta dell'azione nel menu. La quantità di biscotti o carezze è generata casualmente dal programma.

### Output e risultati

Valori aggiornati di soddisfazione e sazietà, messaggi sullo stato di felicità o tristezza e messaggio di morte quando viene raggiunta una condizione terminale.

### Classi e responsabilità

`Main` gestisce creazione, menu e ciclo di gioco; `Tamagotchi` memorizza nome, sazietà e soddisfazione e implementa gli effetti di biscotti e carezze, oltre alle verifiche di stato.

### Concetti di programmazione applicati

- Classi e oggetti
- Incapsulamento dello stato
- Metodi che modificano gli attributi
- Condizioni booleane
- Generazione di valori casuali

### Struttura del progetto

**Package**

- `it/unibs/fp/Tamagotchi`

**File sorgente Java**

- `Main.java`
- `Tamagotchi.java`

### Dipendenze e librerie

- Utilizza la libreria didattica `UniBSFpLib` (package `it.unibs.fp.mylib`) per funzionalità di input, menu, estrazioni casuali e/o gestione dei file, secondo le classi effettivamente importate.

- Il progetto utilizza le impostazioni Eclipse presenti nei file `.project` e `.classpath`.

### Ambiente di sviluppo

- Linguaggio: Java.
- IDE: Eclipse.
- Progetto: `ES04_Tamagotchi `.

### Importazione in Eclipse

1. Aprire Eclipse e selezionare il workspace.
2. Selezionare **File → Import… → General → Existing Projects into Workspace**.
3. Indicare la cartella principale della repository `Java Programming-Exercises`.
4. Selezionare il progetto `ES04_Tamagotchi ` e completare l'importazione.
5. Se il progetto utilizza `UniBSFpLib`, importare anche tale progetto nello stesso workspace e verificare il riferimento nel Build Path.

### Compilazione ed esecuzione

1. Verificare che il progetto abbia un JRE/JDK configurato e che le eventuali dipendenze siano risolte.
2. Aprire il package indicato sopra nella cartella `src`.
3. Individuare `Main.java`.
4. Fare clic destro su `Main.java` e selezionare **Run As → Java Application**.
5. Seguire le richieste e le opzioni mostrate nella console.

---

## English Version

### Description

Text-based simulation of a virtual Tamagotchi that must be cared for by keeping hunger/satiety and affection/satisfaction balanced. The user creates one pet, sets its initial values and interacts with it by choosing to give it biscuits or affection. After each action, the program updates and displays its parameters and checks whether the Tamagotchi is happy, sad or dead.

### Program operation

- At startup, the user enters the Tamagotchi's name, initial affection/satisfaction and satiety values. Both initial values must be between 0 and 100.
- The program displays the conditions for happiness, sadness and death, then presents a menu with two actions: give biscuits or give affection.
- When biscuits are selected, a random quantity from 1 to 20 is generated. Each biscuit increases satiety by 10% of its current value; satiety is capped at 100. Satisfaction decreases according to the number of biscuits.
- When affection is selected, a random quantity from 1 to 20 is generated. Satisfaction increases by that amount up to 100, while satiety decreases according to the amount of affection.
- After each action, the updated state is displayed. The Tamagotchi is happy when satisfaction is above 80 and satiety is between 70 and 90; it is sad when satisfaction is below 30, satiety is below 30 or satiety is above 90.
- The simulation ends when satisfaction reaches 0 or satiety reaches 0 or 100. The user can also exit through the menu.

### Required input

Tamagotchi name; initial satisfaction and satiety values (0–100); menu action. The number of biscuits or affection units is generated randomly by the program.

### Output and results

Updated satisfaction and satiety values, messages describing happiness or sadness, and a death message when a terminal condition is reached.

### Classes and responsibilities

`Main` handles creation, the menu and the game loop; `Tamagotchi` stores the name, satiety and satisfaction and implements the effects of biscuits and affection, together with state checks.

### Programming concepts

- Classi e oggetti
- Incapsulamento dello stato
- Metodi che modificano gli attributi
- Condizioni booleane
- Generazione di valori casuali

### Project structure

**Packages**

- `it/unibs/fp/Tamagotchi`

**Java source files**

- `Main.java`
- `Tamagotchi.java`

### Dependencies and libraries

- Uses the teaching library `UniBSFpLib` (package `it.unibs.fp.mylib`) for input, menu, random extraction and/or file-handling utilities, according to the classes imported by the source files.

- The project uses the Eclipse configuration files `.project` and `.classpath`.

### Development environment

- Language: Java.
- IDE: Eclipse.
- Project: `ES04_Tamagotchi `.

### Importing into Eclipse

1. Open Eclipse and select the workspace.
2. Select **File → Import… → General → Existing Projects into Workspace**.
3. Choose the root folder of the `Java Programming-Exercises` repository.
4. Select the `ES04_Tamagotchi ` project and complete the import.
5. If the project uses `UniBSFpLib`, import that project into the same workspace and check the Build Path reference.

### Building and running

1. Make sure a JRE/JDK is configured and all dependencies are resolved.
2. Open the package listed above under `src`.
3. Locate `Main.java`.
4. Right-click `Main.java` and select **Run As → Java Application**.
5. Follow the prompts and options displayed in the console.


