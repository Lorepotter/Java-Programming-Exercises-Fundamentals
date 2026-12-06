# ES01_CuorISolitari

## Versione Italiana

### Descrizione

Applicazione da console per gestire un singolo profilo denominato “cuore solitario”. Il programma raccoglie i dati essenziali della persona e li rappresenta attraverso un oggetto, permettendo poi di confrontare due profili per stabilire se risultano affini secondo le regole implementate nella classe `CuoreSolitario`.

### Funzionamento del programma

- All'avvio viene richiesto di creare un profilo. L'utente inserisce un pseudonimo, l'età e il sesso; i dati vengono utilizzati per costruire un oggetto `CuoreSolitario`.
- Il profilo memorizza i tre attributi e mette a disposizione metodi di lettura e modifica, oltre a una rappresentazione testuale tramite `toString()`.
- Il metodo `isAffine(CuoreSolitario altro)` consente di confrontare il profilo corrente con un altro profilo e restituisce un valore booleano in base ai criteri di affinità definiti nel codice.
- La classe `Main` gestisce l'interazione e la creazione del profilo tramite il metodo `creaCuoreSolitario()`.

### Dati richiesti in input

Pseudonimo, età e sesso per il profilo da creare. Per il confronto di affinità è necessario disporre di un secondo oggetto `CuoreSolitario`.

### Output e risultati

Visualizzazione testuale dei dati del profilo e, quando viene invocato il confronto, esito booleano dell'affinità.

### Classi e responsabilità

`Main` gestisce l'avvio e l'acquisizione dei dati; `CuoreSolitario` incapsula pseudonimo, età e sesso e implementa il confronto di affinità.

### Concetti di programmazione applicati

- Classi e oggetti
- Incapsulamento
- Attributi e metodi
- Confronto tra oggetti e valori booleani

### Struttura del progetto

**Package**

- `it/unibs/fp/CuorISolitari`

**File sorgente Java**

- `CuoreSolitario.java`
- `Main.java`

### Dipendenze e librerie

- Utilizza la libreria didattica `UniBSFpLib` (package `it.unibs.fp.mylib`) per funzionalità di input, menu, estrazioni casuali e/o gestione dei file, secondo le classi effettivamente importate.

- Il progetto utilizza le impostazioni Eclipse presenti nei file `.project` e `.classpath`.

### Ambiente di sviluppo

- Linguaggio: Java.
- IDE: Eclipse.
- Progetto: `ES01_CuorISolitari `.

### Importazione in Eclipse

1. Aprire Eclipse e selezionare il workspace.
2. Selezionare **File → Import… → General → Existing Projects into Workspace**.
3. Indicare la cartella principale della repository `Java Programming-Exercises`.
4. Selezionare il progetto `ES01_CuorISolitari ` e completare l'importazione.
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

Console application for managing a single profile called a “lonely heart”. It collects the person's basic details and stores them in an object; two profiles can then be compared to determine whether they are compatible according to the rules implemented in `CuoreSolitario`.

### Program operation

- At startup, the program asks the user to create a profile by entering a nickname, age and sex. These values are used to instantiate a `CuoreSolitario` object.
- The profile stores the three attributes and provides getter and setter methods, as well as a textual representation through `toString()`.
- The `isAffine(CuoreSolitario altro)` method compares the current profile with another profile and returns a boolean result according to the compatibility criteria implemented in the source code.
- The `Main` class handles program startup and profile creation through `creaCuoreSolitario()`.

### Required input

Nickname, age and sex for the profile. A second `CuoreSolitario` object is required when the compatibility comparison is performed.

### Output and results

Textual display of the profile details and, when the comparison method is called, a boolean compatibility result.

### Classes and responsibilities

`Main` handles startup and data entry; `CuoreSolitario` encapsulates nickname, age and sex and implements the compatibility comparison.

### Programming concepts

- Classi e oggetti
- Incapsulamento
- Attributi e metodi
- Confronto tra oggetti e valori booleani

### Project structure

**Packages**

- `it/unibs/fp/CuorISolitari`

**Java source files**

- `CuoreSolitario.java`
- `Main.java`

### Dependencies and libraries

- Uses the teaching library `UniBSFpLib` (package `it.unibs.fp.mylib`) for input, menu, random extraction and/or file-handling utilities, according to the classes imported by the source files.

- The project uses the Eclipse configuration files `.project` and `.classpath`.

### Development environment

- Language: Java.
- IDE: Eclipse.
- Project: `ES01_CuorISolitari `.

### Importing into Eclipse

1. Open Eclipse and select the workspace.
2. Select **File → Import… → General → Existing Projects into Workspace**.
3. Choose the root folder of the `Java Programming-Exercises` repository.
4. Select the `ES01_CuorISolitari ` project and complete the import.
5. If the project uses `UniBSFpLib`, import that project into the same workspace and check the Build Path reference.

### Building and running

1. Make sure a JRE/JDK is configured and all dependencies are resolved.
2. Open the package listed above under `src`.
3. Locate `Main.java`.
4. Right-click `Main.java` and select **Run As → Java Application**.
5. Follow the prompts and options displayed in the console.


