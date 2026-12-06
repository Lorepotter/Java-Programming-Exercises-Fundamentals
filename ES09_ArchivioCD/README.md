# ES09_ArchivioCD

## Versione Italiana

### Descrizione

Applicazione da console per creare e consultare un archivio di CD musicali. Ogni CD contiene titolo, autore e una raccolta di brani; ciascun brano è descritto dal titolo e dalla durata, suddivisa in minuti e secondi. Il menu permette di aggiungere CD, cercarli, eliminarli, estrarre un brano casuale e visualizzare l'intero archivio.

### Funzionamento del programma

- All'avvio viene creato un archivio vuoto e viene mostrato il menu principale, che rimane attivo fino alla scelta di uscita.
- Con l'inserimento di un CD vengono acquisiti i dati identificativi del disco e il numero/dettaglio dei brani previsti dal flusso di creazione. I brani vengono creati come oggetti `Brano` e associati al relativo oggetto `CD`.
- La ricerca richiede il titolo del CD. Se il disco è presente, ne viene mostrata la scheda; altrimenti viene comunicato che non è stato trovato.
- L'eliminazione richiede il titolo del CD e rimuove il disco corrispondente, se presente nell'archivio.
- L'estrazione casuale seleziona un CD dell'archivio e un brano casuale tra quelli associati, utilizzando i metodi di estrazione delle classi `ArchivioCD` e `CD`.
- La visualizzazione completa scorre l'archivio e stampa i dati di ogni CD e dei relativi brani. Le operazioni che richiedono un archivio non vuoto vengono gestite verificando prima `isVuoto()`.

### Dati richiesti in input

Titolo e autore del CD e informazioni dei brani (titolo e durata in minuti/secondi); titolo del CD per ricerca o eliminazione.

### Output e risultati

Scheda del CD cercato, archivio completo, messaggi relativi a ricerca/eliminazione ed eventuale brano estratto casualmente.

### Classi e responsabilità

`Main` gestisce il menu e le operazioni; `ArchivioCD` mantiene la raccolta e implementa aggiunta, ricerca, eliminazione, estrazione casuale e stampa; `CD` contiene i dati del disco e i suoi brani; `Brano` rappresenta titolo e durata.

### Concetti di programmazione applicati

- Classi e oggetti
- Composizione tra archivio, CD e brani
- Collezioni di oggetti
- Ricerca e rimozione
- Estrazione casuale

### Struttura del progetto

**Package**

- `it/unibs/fp/ArchivioCD`

**File sorgente Java**

- `ArchivioCD.java`
- `Brano.java`
- `CD.java`
- `Main.java`

### Dipendenze e librerie

- Utilizza la libreria didattica `UniBSFpLib` (package `it.unibs.fp.mylib`) per funzionalità di input, menu, estrazioni casuali e/o gestione dei file, secondo le classi effettivamente importate.

- Il progetto utilizza le impostazioni Eclipse presenti nei file `.project` e `.classpath`.

### Ambiente di sviluppo

- Linguaggio: Java.
- IDE: Eclipse.
- Progetto: `ES09_ArchivioCD `.

### Importazione in Eclipse

1. Aprire Eclipse e selezionare il workspace.
2. Selezionare **File → Import… → General → Existing Projects into Workspace**.
3. Indicare la cartella principale della repository `Java Programming-Exercises`.
4. Selezionare il progetto `ES09_ArchivioCD ` e completare l'importazione.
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

Console application for creating and browsing a music CD archive. Each CD stores a title, an author and a collection of tracks; each track is described by its title and duration in minutes and seconds. The menu allows users to add CDs, search for them, remove them, select a random track and display the entire archive.

### Program operation

- At startup, an empty archive is created and the main menu is displayed. The menu remains active until the user chooses to exit.
- When a CD is added, its identifying details and the track information required by the creation flow are entered. Tracks are created as `Brano` objects and associated with the corresponding `CD` object.
- Search asks for a CD title. If the disc exists, its details are displayed; otherwise, the program reports that it was not found.
- Removal asks for a CD title and deletes the matching disc if it exists in the archive.
- Random selection chooses a CD from the archive and a random track associated with it, using the selection methods implemented by `ArchivioCD` and `CD`.
- The full display operation iterates through the archive and prints each CD and its tracks. Operations requiring existing data first check `isVuoto()`.

### Required input

CD title and author, together with track details (title and duration in minutes/seconds); CD title for search or removal.

### Output and results

Details of a searched CD, the complete archive, search/removal messages and, when requested, a randomly selected track.

### Classes and responsibilities

`Main` handles the menu and operations; `ArchivioCD` manages the collection and implements adding, searching, removal, random selection and display; `CD` stores disc details and tracks; `Brano` represents a track title and duration.

### Programming concepts

- Classi e oggetti
- Composizione tra archivio, CD e brani
- Collezioni di oggetti
- Ricerca e rimozione
- Estrazione casuale

### Project structure

**Packages**

- `it/unibs/fp/ArchivioCD`

**Java source files**

- `ArchivioCD.java`
- `Brano.java`
- `CD.java`
- `Main.java`

### Dependencies and libraries

- Uses the teaching library `UniBSFpLib` (package `it.unibs.fp.mylib`) for input, menu, random extraction and/or file-handling utilities, according to the classes imported by the source files.

- The project uses the Eclipse configuration files `.project` and `.classpath`.

### Development environment

- Language: Java.
- IDE: Eclipse.
- Project: `ES09_ArchivioCD `.

### Importing into Eclipse

1. Open Eclipse and select the workspace.
2. Select **File → Import… → General → Existing Projects into Workspace**.
3. Choose the root folder of the `Java Programming-Exercises` repository.
4. Select the `ES09_ArchivioCD ` project and complete the import.
5. If the project uses `UniBSFpLib`, import that project into the same workspace and check the Build Path reference.

### Building and running

1. Make sure a JRE/JDK is configured and all dependencies are resolved.
2. Open the package listed above under `src`.
3. Locate `Main.java`.
4. Right-click `Main.java` and select **Run As → Java Application**.
5. Follow the prompts and options displayed in the console.


