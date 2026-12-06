# ES02_PuntiRette

## Versione Italiana

### Descrizione

Programma didattico per rappresentare punti del piano cartesiano e rette definite a partire da punti. L'applicazione acquisisce coordinate, costruisce oggetti geometrici e utilizza i metodi delle classi per calcolare distanze e ottenere la rappresentazione testuale degli elementi.

### Funzionamento del programma

- La classe `Main` avvia il programma e crea i punti attraverso il metodo `creaPunto()`, acquisendo le coordinate cartesiane.
- La classe `Punto` memorizza le coordinate `x` e `y`; consente di leggerle e modificarle, calcolare la distanza da un altro punto e ottenere una descrizione testuale.
- La classe `Retta` rappresenta la retta costruita a partire dai punti previsti dal relativo costruttore e fornisce la propria rappresentazione tramite `toString()`.
- Il flusso mostra l'applicazione dei concetti di composizione tra oggetti e modellazione di elementi geometrici.

### Dati richiesti in input

Coordinate cartesiane `x` e `y` dei punti da creare, richieste durante l'esecuzione.

### Output e risultati

Rappresentazioni testuali dei punti e della retta e valori di distanza calcolati quando richiesti dal programma.

### Classi e responsabilità

`Main` gestisce l'acquisizione; `Punto` rappresenta un punto cartesiano e calcola distanze; `Retta` modella una retta e ne produce la descrizione testuale.

### Concetti di programmazione applicati

- Classi e oggetti
- Incapsulamento delle coordinate
- Metodi di istanza
- Composizione e modellazione geometrica

### Struttura del progetto

**Package**

- `it/unibs/fp/PuntiRette`

**File sorgente Java**

- `Main.java`
- `Punto.java`
- `Retta.java`

### Dipendenze e librerie

- Utilizza la libreria didattica `UniBSFpLib` (package `it.unibs.fp.mylib`) per funzionalità di input, menu, estrazioni casuali e/o gestione dei file, secondo le classi effettivamente importate.

- Il progetto utilizza le impostazioni Eclipse presenti nei file `.project` e `.classpath`.

### Ambiente di sviluppo

- Linguaggio: Java.
- IDE: Eclipse.
- Progetto: `ES02_PuntiRette `.

### Importazione in Eclipse

1. Aprire Eclipse e selezionare il workspace.
2. Selezionare **File → Import… → General → Existing Projects into Workspace**.
3. Indicare la cartella principale della repository `Java Programming-Exercises`.
4. Selezionare il progetto `ES02_PuntiRette ` e completare l'importazione.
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

Educational program for representing points in the Cartesian plane and lines defined from points. The application reads coordinates, creates geometric objects and uses class methods to calculate distances and provide textual representations of the elements.

### Program operation

- `Main` starts the application and creates points through `creaPunto()`, reading their Cartesian coordinates.
- `Punto` stores the `x` and `y` coordinates, provides getter and setter methods, calculates the distance from another point and returns a textual representation.
- `Retta` represents the line created from the points required by its constructor and provides its textual representation through `toString()`.
- The program demonstrates object composition and the modelling of geometric entities.

### Required input

Cartesian `x` and `y` coordinates for the points, entered during execution.

### Output and results

Textual representations of points and the line, together with distance values whenever requested by the program.

### Classes and responsibilities

`Main` handles input; `Punto` models a Cartesian point and calculates distances; `Retta` models a line and provides its textual description.

### Programming concepts

- Classi e oggetti
- Incapsulamento delle coordinate
- Metodi di istanza
- Composizione e modellazione geometrica

### Project structure

**Packages**

- `it/unibs/fp/PuntiRette`

**Java source files**

- `Main.java`
- `Punto.java`
- `Retta.java`

### Dependencies and libraries

- Uses the teaching library `UniBSFpLib` (package `it.unibs.fp.mylib`) for input, menu, random extraction and/or file-handling utilities, according to the classes imported by the source files.

- The project uses the Eclipse configuration files `.project` and `.classpath`.

### Development environment

- Language: Java.
- IDE: Eclipse.
- Project: `ES02_PuntiRette `.

### Importing into Eclipse

1. Open Eclipse and select the workspace.
2. Select **File → Import… → General → Existing Projects into Workspace**.
3. Choose the root folder of the `Java Programming-Exercises` repository.
4. Select the `ES02_PuntiRette ` project and complete the import.
5. If the project uses `UniBSFpLib`, import that project into the same workspace and check the Build Path reference.

### Building and running

1. Make sure a JRE/JDK is configured and all dependencies are resolved.
2. Open the package listed above under `src`.
3. Locate `Main.java`.
4. Right-click `Main.java` and select **Run As → Java Application**.
5. Follow the prompts and options displayed in the console.


