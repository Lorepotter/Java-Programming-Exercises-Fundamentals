# ES06_FigureGeometriche

## Versione Italiana

### Descrizione

Applicazione interattiva per creare e gestire una raccolta di figure geometriche piane. L'utente può aggiungere rettangoli, quadrati e cerchi, specificandone le dimensioni. Le figure vengono conservate in una lista comune e possono essere visualizzate insieme ai rispettivi perimetri e aree.

### Funzionamento del programma

- All'avvio viene inizializzata una lista di oggetti di tipo `FigureGeometriche` e viene mostrato un menu con le operazioni disponibili.
- Per creare un rettangolo vengono richiesti base e altezza; per un quadrato viene richiesto il lato; per un cerchio viene richiesto il raggio. Le misure sono acquisite come valori numerici non negativi.
- Ogni figura creata viene aggiunta alla lista comune. Le classi concrete forniscono la propria descrizione testuale e i metodi per calcolare perimetro e area.
- Quando si sceglie la visualizzazione, il programma controlla prima che la lista non sia vuota. Se contiene figure, le scorre una alla volta e stampa descrizione, perimetro e area di ciascuna.
- Il menu consente di creare più figure di seguito e visualizzare l'intera raccolta; la simulazione termina con la scelta di uscita.

### Dati richiesti in input

Dimensioni geometriche: base e altezza per il rettangolo, lato per il quadrato, raggio per il cerchio.

### Output e risultati

Descrizione di ciascuna figura registrata, perimetro e area calcolati.

### Classi e responsabilità

`Main` gestisce menu e raccolta; `FigureGeometriche` costituisce il tipo comune delle figure; `Rettangolo`, `Quadrato` e `Cerchio` rappresentano le figure concrete e implementano le relative proprietà e operazioni geometriche.

### Concetti di programmazione applicati

- Classi e oggetti
- Gerarchia/tipo comune delle figure
- Polimorfismo nell'uso delle operazioni geometriche
- Collezioni di oggetti
- Calcolo di area e perimetro

### Struttura del progetto

**Package**

- `it/unibs/fp/FigureGeometriche`

**File sorgente Java**

- `Cerchio.java`
- `FigureGeometriche.java`
- `Main.java`
- `Quadrato.java`
- `Rettangolo.java`

### Dipendenze e librerie

- Utilizza la libreria didattica `UniBSFpLib` (package `it.unibs.fp.mylib`) per funzionalità di input, menu, estrazioni casuali e/o gestione dei file, secondo le classi effettivamente importate.

- Il progetto utilizza le impostazioni Eclipse presenti nei file `.project` e `.classpath`.

### Ambiente di sviluppo

- Linguaggio: Java.
- IDE: Eclipse.
- Progetto: `ES06_FigureGeometriche `.

### Importazione in Eclipse

1. Aprire Eclipse e selezionare il workspace.
2. Selezionare **File → Import… → General → Existing Projects into Workspace**.
3. Indicare la cartella principale della repository `Java Programming-Exercises`.
4. Selezionare il progetto `ES06_FigureGeometriche ` e completare l'importazione.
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

Interactive application for creating and managing a collection of two-dimensional geometric shapes. The user can add rectangles, squares and circles by entering their dimensions. Shapes are stored in a shared list and can be displayed together with their perimeter and area.

### Program operation

- At startup, a list of `FigureGeometriche` objects is initialized and a menu with the available operations is displayed.
- To create a rectangle, the user enters its base and height; for a square, the side is requested; for a circle, the radius is requested. Measurements are read as non-negative numeric values.
- Each created shape is added to the shared list. Concrete shape classes provide their textual description and the methods used to calculate perimeter and area.
- When display is selected, the program first checks whether the list is empty. If it contains shapes, it iterates through them and prints each description, perimeter and area.
- The menu allows multiple shapes to be created and the entire collection to be displayed; the application ends when the user selects exit.

### Required input

Geometric dimensions: base and height for a rectangle, side for a square and radius for a circle.

### Output and results

Description of each stored shape, together with its calculated perimeter and area.

### Classes and responsibilities

`Main` handles the menu and collection; `FigureGeometriche` is the common shape type; `Rettangolo`, `Quadrato` and `Cerchio` represent concrete shapes and implement their geometric properties and operations.

### Programming concepts

- Classi e oggetti
- Gerarchia/tipo comune delle figure
- Polimorfismo nell'uso delle operazioni geometriche
- Collezioni di oggetti
- Calcolo di area e perimetro

### Project structure

**Packages**

- `it/unibs/fp/FigureGeometriche`

**Java source files**

- `Cerchio.java`
- `FigureGeometriche.java`
- `Main.java`
- `Quadrato.java`
- `Rettangolo.java`

### Dependencies and libraries

- Uses the teaching library `UniBSFpLib` (package `it.unibs.fp.mylib`) for input, menu, random extraction and/or file-handling utilities, according to the classes imported by the source files.

- The project uses the Eclipse configuration files `.project` and `.classpath`.

### Development environment

- Language: Java.
- IDE: Eclipse.
- Project: `ES06_FigureGeometriche `.

### Importing into Eclipse

1. Open Eclipse and select the workspace.
2. Select **File → Import… → General → Existing Projects into Workspace**.
3. Choose the root folder of the `Java Programming-Exercises` repository.
4. Select the `ES06_FigureGeometriche ` project and complete the import.
5. If the project uses `UniBSFpLib`, import that project into the same workspace and check the Build Path reference.

### Building and running

1. Make sure a JRE/JDK is configured and all dependencies are resolved.
2. Open the package listed above under `src`.
3. Locate `Main.java`.
4. Right-click `Main.java` and select **Run As → Java Application**.
5. Follow the prompts and options displayed in the console.


