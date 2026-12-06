# ES05_Libretto

## Versione Italiana

### Descrizione

Applicazione da console per gestire un libretto universitario composto da esami. Per ogni esame vengono memorizzati materia, CFU e voto. Attraverso un menu è possibile inserire e visualizzare gli esami, calcolare la media ponderata, verificare il superamento di un esame, eliminare un esame e filtrare gli esami in base al voto.

### Funzionamento del programma

- All'avvio viene creato un libretto vuoto e mostrato il menu principale. Le operazioni disponibili sono richiamate fino a quando l'utente sceglie l'uscita.
- L'inserimento richiede materia, CFU e voto. La materia non può essere vuota; i CFU sono acquisiti come intero non negativo e il voto è controllato nell'intervallo previsto dal programma (18–30). L'oggetto `Esame` viene aggiunto alla raccolta gestita da `Libretto`.
- La visualizzazione stampa l'elenco degli esami registrati. Se il libretto è vuoto, le operazioni che richiedono la presenza di esami segnalano che non possono essere eseguite.
- Il calcolo della media utilizza i CFU come pesi: ogni voto contribuisce in proporzione ai crediti dell'esame. Se non ci sono esami, il programma segnala che la media non è disponibile.
- La ricerca chiede il nome della materia e verifica se l'esame risulta superato nell'elenco.
- L'eliminazione richiede il nome dell'esame da rimuovere e aggiorna la visualizzazione del libretto.
- Le due funzioni di filtro permettono di visualizzare gli esami superati in base a una soglia di voto e di individuare/rimuovere gli esami secondo la soglia richiesta dal menu.

### Dati richiesti in input

Materia, CFU e voto per ogni esame; nome della materia per la ricerca o eliminazione; voto-soglia per le operazioni di selezione.

### Output e risultati

Elenco degli esami, esito della ricerca, media ponderata, elenco degli esami selezionati in base al voto e conferma visiva dell'aggiornamento dopo l'eliminazione.

### Classi e responsabilità

`Main` gestisce il menu e acquisisce i dati; `Esame` rappresenta un singolo esame con materia, CFU e voto; `Libretto` gestisce la raccolta e le operazioni di inserimento, visualizzazione, calcolo, ricerca, eliminazione e selezione.

### Concetti di programmazione applicati

- Classi e oggetti
- Collezioni di oggetti
- Incapsulamento
- Cicli e ricerca
- Calcolo della media ponderata
- Menu e selezione delle operazioni

### Struttura del progetto

**Package**

- `it/unibs/fp/Libretto`

**File sorgente Java**

- `Esame.java`
- `Libretto.java`
- `Main.java`

### Dipendenze e librerie

- Utilizza la libreria didattica `UniBSFpLib` (package `it.unibs.fp.mylib`) per funzionalità di input, menu, estrazioni casuali e/o gestione dei file, secondo le classi effettivamente importate.

- Il progetto utilizza le impostazioni Eclipse presenti nei file `.project` e `.classpath`.

### Ambiente di sviluppo

- Linguaggio: Java.
- IDE: Eclipse.
- Progetto: `ES05_Libretto `.

### Importazione in Eclipse

1. Aprire Eclipse e selezionare il workspace.
2. Selezionare **File → Import… → General → Existing Projects into Workspace**.
3. Indicare la cartella principale della repository `Java Programming-Exercises`.
4. Selezionare il progetto `ES05_Libretto ` e completare l'importazione.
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

Console application for managing a university transcript containing exams. Each exam stores a subject, credits (CFU) and grade. A menu allows the user to add and display exams, calculate the weighted average, check whether an exam has been passed, remove an exam and filter exams by grade.

### Program operation

- At startup, an empty transcript is created and the main menu is displayed. Operations can be repeated until the user chooses to exit.
- Adding an exam requires a subject, credits and grade. The subject cannot be empty; credits are read as a non-negative integer and the grade is checked against the range used by the program (18–30). An `Esame` object is added to the collection managed by `Libretto`.
- The display operation prints all registered exams. If the transcript is empty, operations that require existing exams report that they cannot be performed.
- The average calculation uses credits as weights: each grade contributes proportionally to the exam's credits. If there are no exams, the program reports that the average is unavailable.
- Search asks for a subject name and checks whether the exam is recorded as passed.
- Removal asks for the subject to delete and then displays the updated transcript.
- The two grade-filtering operations allow the user to list passed exams according to a grade threshold and to identify/remove exams according to the threshold requested by the menu.

### Required input

Subject, credits and grade for each exam; subject name for searching or removal; grade threshold for filtering operations.

### Output and results

Exam list, search result, weighted average, exams selected by grade and an updated display after removal.

### Classes and responsibilities

`Main` handles the menu and input; `Esame` represents one exam with subject, credits and grade; `Libretto` manages the collection and its add, display, calculate, search, remove and filter operations.

### Programming concepts

- Classi e oggetti
- Collezioni di oggetti
- Incapsulamento
- Cicli e ricerca
- Calcolo della media ponderata
- Menu e selezione delle operazioni

### Project structure

**Packages**

- `it/unibs/fp/Libretto`

**Java source files**

- `Esame.java`
- `Libretto.java`
- `Main.java`

### Dependencies and libraries

- Uses the teaching library `UniBSFpLib` (package `it.unibs.fp.mylib`) for input, menu, random extraction and/or file-handling utilities, according to the classes imported by the source files.

- The project uses the Eclipse configuration files `.project` and `.classpath`.

### Development environment

- Language: Java.
- IDE: Eclipse.
- Project: `ES05_Libretto `.

### Importing into Eclipse

1. Open Eclipse and select the workspace.
2. Select **File → Import… → General → Existing Projects into Workspace**.
3. Choose the root folder of the `Java Programming-Exercises` repository.
4. Select the `ES05_Libretto ` project and complete the import.
5. If the project uses `UniBSFpLib`, import that project into the same workspace and check the Build Path reference.

### Building and running

1. Make sure a JRE/JDK is configured and all dependencies are resolved.
2. Open the package listed above under `src`.
3. Locate `Main.java`.
4. Right-click `Main.java` and select **Run As → Java Application**.
5. Follow the prompts and options displayed in the console.


