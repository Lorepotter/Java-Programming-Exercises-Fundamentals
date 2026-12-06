# ES03_Pip

## Versione Italiana

### Descrizione

Piccola simulazione testuale di un personaggio chiamato Pip, rappresentato da un nome, una posizione nel piano cartesiano, un tempo di vita e la distanza complessivamente percorsa. L'utente può creare Pip e successivamente spostarlo inserendo gli spostamenti orizzontale e verticale; dopo ogni operazione il programma controlla le condizioni di Game Over.

### Funzionamento del programma

- Il menu testuale propone tre scelte: uscire, creare Pip oppure spostare Pip. Se si tenta di scegliere lo spostamento prima della creazione, il programma forza la scelta di creazione.
- Durante la creazione vengono richiesti nome, coordinata `x`, coordinata `y` e tempo di vita iniziale. Viene creato un `Punto` per la posizione e un oggetto `Pip` che conserva anche la posizione iniziale.
- Quando si sceglie lo spostamento, l'utente inserisce `deltaX` e `deltaY`. La posizione viene aggiornata sommando gli spostamenti alle coordinate correnti.
- La distanza del singolo spostamento viene calcolata con la formula euclidea √(deltaX² + deltaY²) e aggiunta alla distanza totale percorsa.
- Il tempo di vita viene decrementato della parte intera della distanza accumulata. Il programma stampa lo stato aggiornato di Pip dopo l'operazione.
- Si verifica il Game Over quando il tempo di vita è minore o uguale a zero oppure una delle coordinate supera i limiti -99,99 e +99,99. In tal caso la simulazione termina.

### Dati richiesti in input

Nome di Pip, coordinate iniziali `x` e `y`, tempo di vita iniziale; per ogni spostamento, valori `deltaX` e `deltaY`.

### Output e risultati

Nome, posizione corrente, tempo di vita residuo e distanza totale percorsa. In caso di superamento delle condizioni previste viene stampato il messaggio di Game Over.

### Classi e responsabilità

`Main` gestisce il menu, la creazione e gli spostamenti; `Pip` conserva stato, posizione, tempo di vita e distanza; `Punto` rappresenta la posizione cartesiana e consente di aggiornarne le coordinate.

### Concetti di programmazione applicati

- Classi e oggetti
- Composizione tra `Pip` e `Punto`
- Aggiornamento dello stato
- Calcolo della distanza euclidea
- Controllo di condizioni di terminazione

### Struttura del progetto

**Package**

- `it/unibs/fp/Pip`

**File sorgente Java**

- `Main.java`
- `Pip.java`
- `Punto.java`

### Dipendenze e librerie

- Non risultano import diretti della libreria didattica `UniBSFpLib` nei sorgenti di questo progetto.

- Il progetto utilizza le impostazioni Eclipse presenti nei file `.project` e `.classpath`.

### Ambiente di sviluppo

- Linguaggio: Java.
- IDE: Eclipse.
- Progetto: `ES03_Pip`.

### Importazione in Eclipse

1. Aprire Eclipse e selezionare il workspace.
2. Selezionare **File → Import… → General → Existing Projects into Workspace**.
3. Indicare la cartella principale della repository `Java Programming-Exercises`.
4. Selezionare il progetto `ES03_Pip` e completare l'importazione.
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

Text-based simulation of a character called Pip, represented by a name, a position in the Cartesian plane, a lifetime value and the total distance travelled. The user can create Pip and then move it by entering horizontal and vertical offsets; after each operation the program checks the Game Over conditions.

### Program operation

- The text menu offers three choices: exit, create Pip or move Pip. If the user requests a move before creating Pip, the program redirects the choice to creation.
- Creation asks for Pip's name, initial `x` and `y` coordinates and starting lifetime. A `Punto` object is created for the position and a `Pip` object stores the character's state, including its initial position.
- For a move, the user enters `deltaX` and `deltaY`. The current coordinates are updated by adding these offsets.
- The distance of each move is calculated using the Euclidean formula √(deltaX² + deltaY²) and added to the total distance travelled.
- The lifetime is decreased by the integer part of the accumulated distance. The updated state of Pip is then displayed.
- Game Over occurs when the lifetime is less than or equal to zero or either coordinate is outside the range -99.99 to +99.99. The simulation then stops.

### Required input

Pip's name, initial `x` and `y` coordinates and starting lifetime; for each move, `deltaX` and `deltaY` values.

### Output and results

Pip's name, current position, remaining lifetime and total distance travelled. A Game Over message is displayed when one of the specified conditions is met.

### Classes and responsibilities

`Main` handles the menu, creation and movement; `Pip` stores the character's state, position, lifetime and distance; `Punto` represents the Cartesian position and allows its coordinates to be updated.

### Programming concepts

- Classi e oggetti
- Composizione tra `Pip` e `Punto`
- Aggiornamento dello stato
- Calcolo della distanza euclidea
- Controllo di condizioni di terminazione

### Project structure

**Packages**

- `it/unibs/fp/Pip`

**Java source files**

- `Main.java`
- `Pip.java`
- `Punto.java`

### Dependencies and libraries

- No direct imports from the teaching library `UniBSFpLib` were found in this project's source files.

- The project uses the Eclipse configuration files `.project` and `.classpath`.

### Development environment

- Language: Java.
- IDE: Eclipse.
- Project: `ES03_Pip`.

### Importing into Eclipse

1. Open Eclipse and select the workspace.
2. Select **File → Import… → General → Existing Projects into Workspace**.
3. Choose the root folder of the `Java Programming-Exercises` repository.
4. Select the `ES03_Pip` project and complete the import.
5. If the project uses `UniBSFpLib`, import that project into the same workspace and check the Build Path reference.

### Building and running

1. Make sure a JRE/JDK is configured and all dependencies are resolved.
2. Open the package listed above under `src`.
3. Locate `Main.java`.
4. Right-click `Main.java` and select **Run As → Java Application**.
5. Follow the prompts and options displayed in the console.


