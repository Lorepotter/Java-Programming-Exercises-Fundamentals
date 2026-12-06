# ES07_TamagotchiZoo

## Versione Italiana

### Descrizione

Evoluzione del progetto Tamagotchi: simula uno zoo composto da più animaletti virtuali appartenenti a specie differenti. Gli esemplari vengono creati inizialmente con una specie scelta casualmente; durante la simulazione ricevono biscotti o carezze in quantità casuale. Ogni specie applica le proprie regole per aggiornare sazietà e affetto e per determinare felicità, tristezza e morte.

### Funzionamento del programma

- All'avvio l'utente sceglie quanti Tamagotchi creare, entro l'intervallo richiesto dal programma. Per ciascun esemplare viene estratta casualmente una delle tre tipologie: Tamagotchi classico, Tamagotchi triste o Tamagotchi gordo.
- Il programma illustra le condizioni di felicità, tristezza e morte previste per ciascuna tipologia, quindi presenta il menu delle azioni.
- Quando si sceglie di dare biscotti, viene generata una quantità casuale e la stessa azione viene applicata ai singoli Tamagotchi ancora presenti nello zoo. La scelta delle carezze funziona in modo analogo, con una quantità casuale.
- Le classi delle diverse specie ridefiniscono il comportamento di alimentazione, carezze e valutazione dello stato: le regole non sono necessariamente uguali per tutti gli esemplari.
- Dopo ogni azione vengono mostrati i valori interni e lo stato dei singoli Tamagotchi. Gli esemplari morti vengono eliminati dalla raccolta.
- Il ciclo termina quando l'utente sceglie di uscire oppure quando tutti i Tamagotchi risultano morti.

### Dati richiesti in input

Numero iniziale di Tamagotchi da creare; scelta dell'azione (biscotti o carezze). Tipologia e quantità dell'azione sono determinate casualmente dal programma.

### Output e risultati

Valori interni e stato di ogni Tamagotchi, messaggi relativi a felicità/tristezza/morte e aggiornamento dello zoo dopo la rimozione degli esemplari morti.

### Classi e responsabilità

`Main` inizializza lo zoo e gestisce il ciclo; `TamagotchiZoo` conserva e gestisce gli esemplari; `Tamagotchi` definisce il comportamento base; `TamagotchiTriste` e `TamagotchiGordo` specializzano le regole per le rispettive tipologie.

### Concetti di programmazione applicati

- Ereditarietà e specializzazione
- Polimorfismo
- Collezioni di oggetti
- Generazione casuale
- Gestione dinamica degli elementi della raccolta

### Struttura del progetto

**Package**

- `it/unibs/fp/TamagotchiZoo`

**File sorgente Java**

- `Main.java`
- `Tamagotchi.java`
- `TamagotchiGordo.java`
- `TamagotchiTriste.java`
- `TamagotchiZoo.java`

### Dipendenze e librerie

- Utilizza la libreria didattica `UniBSFpLib` (package `it.unibs.fp.mylib`) per funzionalità di input, menu, estrazioni casuali e/o gestione dei file, secondo le classi effettivamente importate.

- Il progetto utilizza le impostazioni Eclipse presenti nei file `.project` e `.classpath`.

### Ambiente di sviluppo

- Linguaggio: Java.
- IDE: Eclipse.
- Progetto: `ES07_TamagotchiZoo `.

### Importazione in Eclipse

1. Aprire Eclipse e selezionare il workspace.
2. Selezionare **File → Import… → General → Existing Projects into Workspace**.
3. Indicare la cartella principale della repository `Java Programming-Exercises`.
4. Selezionare il progetto `ES07_TamagotchiZoo ` e completare l'importazione.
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

An extension of the Tamagotchi project: it simulates a zoo containing multiple virtual pets of different species. Pets are initially created with a randomly selected type; during the simulation they receive randomly sized portions of biscuits or affection. Each type applies its own rules to update satiety and affection and to determine happiness, sadness and death.

### Program operation

- At startup, the user chooses how many Tamagotchi pets to create, within the range required by the program. For each pet, one of three types is selected randomly: standard Tamagotchi, sad Tamagotchi or chubby Tamagotchi.
- The program explains the happiness, sadness and death conditions for each type, then displays the action menu.
- When biscuits are selected, a random quantity is generated and the action is applied to each Tamagotchi still in the zoo. The affection option works in the same way, using a randomly generated quantity.
- The classes for the different species override feeding, affection and state evaluation behavior; the rules are not necessarily the same for every type.
- After each action, the internal values and state of each Tamagotchi are displayed. Dead pets are removed from the collection.
- The loop ends when the user chooses to exit or when all Tamagotchi pets are dead.

### Required input

Initial number of Tamagotchi pets; selected action (biscuits or affection). The type and quantity of the action are determined randomly by the program.

### Output and results

Internal values and state of each Tamagotchi, happiness/sadness/death messages and an updated zoo after dead pets are removed.

### Classes and responsibilities

`Main` initializes the zoo and manages the loop; `TamagotchiZoo` stores and manages the pets; `Tamagotchi` defines the base behavior; `TamagotchiTriste` and `TamagotchiGordo` specialize the rules for their respective types.

### Programming concepts

- Ereditarietà e specializzazione
- Polimorfismo
- Collezioni di oggetti
- Generazione casuale
- Gestione dinamica degli elementi della raccolta

### Project structure

**Packages**

- `it/unibs/fp/TamagotchiZoo`

**Java source files**

- `Main.java`
- `Tamagotchi.java`
- `TamagotchiGordo.java`
- `TamagotchiTriste.java`
- `TamagotchiZoo.java`

### Dependencies and libraries

- Uses the teaching library `UniBSFpLib` (package `it.unibs.fp.mylib`) for input, menu, random extraction and/or file-handling utilities, according to the classes imported by the source files.

- The project uses the Eclipse configuration files `.project` and `.classpath`.

### Development environment

- Language: Java.
- IDE: Eclipse.
- Project: `ES07_TamagotchiZoo `.

### Importing into Eclipse

1. Open Eclipse and select the workspace.
2. Select **File → Import… → General → Existing Projects into Workspace**.
3. Choose the root folder of the `Java Programming-Exercises` repository.
4. Select the `ES07_TamagotchiZoo ` project and complete the import.
5. If the project uses `UniBSFpLib`, import that project into the same workspace and check the Build Path reference.

### Building and running

1. Make sure a JRE/JDK is configured and all dependencies are resolved.
2. Open the package listed above under `src`.
3. Locate `Main.java`.
4. Right-click `Main.java` and select **Run As → Java Application**.
5. Follow the prompts and options displayed in the console.


