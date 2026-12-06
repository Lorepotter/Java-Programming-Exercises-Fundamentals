# ES11_Ascensore

## Versione Italiana

### Descrizione

Simulazione testuale articolata di un ascensore che serve un edificio con un numero configurabile di piani e una portata massima definita. Il programma gestisce chiamate con piano di partenza e destinazione, code distinte per le direzioni di salita e discesa, salita e discesa dei passeggeri, capienza, spostamenti e condizioni di arresto. Lo stato dell'ascensore può essere inizializzato manualmente, generato casualmente o recuperato da un file; durante la simulazione è possibile salvare lo stato e gestire una chiamata di emergenza.

### Funzionamento del programma

- All'avvio viene mostrato se il file `Ascensore.txt` esiste. Il menu iniziale consente di impostare i dati manualmente, caricare uno stato salvato oppure generare uno scenario casuale.
- Con l'impostazione manuale si inseriscono portata massima, numero di piani, piano iniziale e numero di chiamate. Per ogni chiamata vengono richiesti piano di partenza e destinazione; i due piani devono essere diversi e compresi nell'edificio.
- Con il caricamento da file viene recuperato lo stato serializzato dell'ascensore, compresi parametri, passeggeri e code. Se il file contiene uno stato senza chiamate e senza passeggeri, il programma permette di inserire nuove chiamate.
- Con la modalità casuale l'utente definisce i valori massimi da utilizzare per generare portata, numero di piani, chiamate e passeggeri; lo scenario viene quindi inizializzato con estrazioni casuali entro gli intervalli previsti.
- Ogni chiamata memorizza piano di partenza, piano di destinazione, direzione e indicazione di attesa. Le chiamate dirette verso l'alto e verso il basso sono organizzate in due `PriorityQueue`, ordinate rispettivamente dai comparatori crescente e decrescente in base al piano di partenza.
- Durante la simulazione l'ascensore si sposta tra i piani, gestisce l'imbarco dei passeggeri compatibilmente con la portata massima e fa scendere quelli che hanno raggiunto il piano di destinazione. I passeggeri che non possono salire perché l'ascensore è pieno restano in attesa.
- Il programma stampa la posizione e lo stato dell'ascensore, il numero di chiamate e i passeggeri saliti o scesi. La simulazione continua finché rimangono chiamate o passeggeri da gestire, salvo interruzione.
- Durante il ciclo l'utente può scegliere di interrompere la simulazione salvando lo stato in un punto specifico. È inoltre prevista una chiamata di emergenza a un piano: quando viene effettuata, la simulazione termina secondo la procedura di emergenza e il risultato può essere salvato.
- Al termine normale, quando non restano chiamate né passeggeri, il programma salva lo stato previsto dall'implementazione. Alla fine viene chiesto se eliminare il file di salvataggio.

### Input richiesti

Portata massima, numero di piani, piano iniziale, chiamate (piano di partenza e destinazione) oppure parametri massimi per la generazione casuale; eventuale scelta di caricamento, salvataggio durante la simulazione, chiamata di emergenza ed eliminazione del file.

### Output prodotti

Stato dell'ascensore durante gli spostamenti, chiamate gestite, passeggeri caricati, scaricati o in attesa, messaggi di fine/interruzione/emergenza e file contenente lo stato serializzato.

### Classi e responsabilità

- `Main` – gestisce le modalità di inizializzazione, il menu e l'interazione con l'utente.
- `Ascensore` – implementa la simulazione, la gestione delle code, il movimento, l'imbarco e lo sbarco dei passeggeri, il salvataggio e il caricamento.
- `AscensoreData` – rappresenta i dati dell'ascensore da conservare e ripristinare.
- `ChiamataAscensore` – modella una richiesta con piano di partenza, piano di destinazione, direzione e stato di attesa.
- `Passeggero` – memorizza il piano di destinazione di un passeggero.
- `DirezioniAscensore` e `DirezioniChiamataAscensore` – enumerazioni delle direzioni.
- `ComparatoreCrescente` e `ComparatoreDecrescente` – ordinano le chiamate nelle code di salita e discesa.
- Le classi `Tester...` – verificano il comportamento delle classi mediante test JUnit 5.

### Diagramma UML delle classi

Nella cartella del progetto è presente `Diagramma UML delle classi.pdf`. Il documento rappresenta le classi principali, gli attributi, i metodi, le enumerazioni e le relazioni tra i componenti del sistema. È utile per comprendere la struttura della simulazione e i rapporti tra ascensore, chiamate e passeggeri.

### Test automatici

Il progetto include classi di test basate su JUnit 5. Per eseguirle, selezionare una classe `Tester...` e utilizzare **Run As → JUnit Test**, dopo aver verificato la configurazione di JUnit 5 nel Build Path.

### Concetti di programmazione applicati

- Classi e oggetti.
- Enumerazioni.
- Code con priorità (`PriorityQueue`).
- Interfaccia `Comparator` e ordinamento personalizzato.
- Serializzazione e persistenza su file.
- Test unitari con JUnit 5.

### Struttura del progetto

**Package**

- `it.unibs.fp.Ascensore`

**File e cartelle principali**

- `src/` – codice sorgente Java e classi di test.
- `doc/` – documentazione Javadoc generata.
- `Diagramma UML delle classi.pdf` – diagramma UML delle classi.
- `.project` e `.classpath` – configurazione Eclipse.
- `.settings/` – impostazioni del progetto Eclipse, se presenti.
- `bin/` e i file `.class` compilati non sono inclusi: vengono rigenerati durante la compilazione.

### Dipendenze e librerie

- Dipendenza dal progetto Eclipse `UniBSFpLib`, package `it.unibs.fp.mylib`, utilizzato per input, menu, estrazioni casuali e gestione dei file.
- Il `.classpath` include il container JUnit 5 per l'esecuzione dei test.

### Ambiente di sviluppo

- Linguaggio: Java.
- IDE: Eclipse.
- Progetto Eclipse: `Ascensore`.

### Importazione in Eclipse

1. Aprire Eclipse e selezionare il workspace.
2. Selezionare **File → Import… → General → Existing Projects into Workspace**.
3. Indicare la cartella principale della repository `Java Programming-Exercises`.
4. Selezionare `ES11_Ascensore ` e completare l'importazione.
5. Importare anche `UniBSFpLib` nello stesso workspace e verificare il riferimento nel Build Path.

### Compilazione ed esecuzione

1. Verificare che un JRE/JDK sia configurato e che la libreria `UniBSFpLib` sia disponibile nel Build Path.
2. Aprire `src/it/unibs/fp/Ascensore` e individuare `Main.java`.
3. Fare clic destro su `Main.java` e selezionare **Run As → Java Application**.
4. Per eseguire i test, selezionare una classe `Tester...` e scegliere **Run As → JUnit Test**, dopo aver configurato JUnit 5.

---

## English Version

### Description

Detailed text-based elevator simulation serving a building with a configurable number of floors and a defined maximum capacity. The application manages calls with origin and destination floors, separate queues for upward and downward travel, passenger boarding and exit, capacity, movement and stopping conditions. The elevator state can be initialized manually, generated randomly or restored from a file; saving during the simulation and an emergency call are also supported.

### Program operation

- At startup, the program reports whether `Ascensore.txt` exists. The initial menu allows the user to enter the data manually, load a saved state or generate a random scenario.
- Manual setup requests maximum capacity, number of floors, starting floor and number of calls. Each call requires an origin and destination floor; these must be different and within the building.
- File loading restores the serialized elevator state, including parameters, passengers and queues. If the file contains a state with no calls and no passengers, the program allows new calls to be entered.
- In random mode, the user specifies upper bounds used to generate capacity, number of floors, calls and passengers; the scenario is then initialized using random values within the supported ranges.
- Each call stores its origin floor, destination floor, direction and waiting status. Upward and downward calls are placed in two separate `PriorityQueue` collections, ordered by the ascending and descending comparators respectively, based on the origin floor.
- During the simulation, the elevator moves between floors, boards passengers subject to its maximum capacity and lets passengers exit when their destination floor is reached. Passengers who cannot board because the elevator is full remain waiting.
- The program displays the elevator's position and state, the number of calls and the passengers who have boarded or exited. The simulation continues while calls or passengers remain, unless it is interrupted.
- During the cycle, the user can choose to interrupt the simulation and save the current state at a specific point. An emergency call to a floor is also available; when triggered, the simulation ends through the emergency procedure and the resulting state can be saved.
- On normal completion, when no calls or passengers remain, the program saves the state specified by the implementation. At the end, the user is asked whether to delete the save file.

### Required input

Maximum capacity, number of floors, starting floor, calls (origin and destination) or upper-bound parameters for random generation; optional choices for loading, saving during simulation, emergency calls and deleting the file.

### Output

Elevator state during movement, handled calls, boarded/exited/waiting passengers, completion/interruption/emergency messages and a file containing the serialized state.

### Classes and responsibilities

- `Main` – handles initialization modes, the menu and user interaction.
- `Ascensore` – implements the simulation, queue management, movement, passenger boarding and exit, saving and loading.
- `AscensoreData` – represents the elevator data to be stored and restored.
- `ChiamataAscensore` – models a request with origin floor, destination floor, direction and waiting status.
- `Passeggero` – stores a passenger's destination floor.
- `DirezioniAscensore` and `DirezioniChiamataAscensore` – direction enums.
- `ComparatoreCrescente` and `ComparatoreDecrescente` – order calls in the upward and downward queues.
- `Tester...` classes – verify class behavior through JUnit 5 tests.

### UML class diagram

The project folder contains `Diagramma UML delle classi.pdf`. It shows the main classes, attributes, methods, enums and relationships between system components. It is useful for understanding the simulation structure and the relationships between the elevator, calls and passengers.

### Automated tests

The project includes JUnit 5 test classes. To run them, select a `Tester...` class and choose **Run As → JUnit Test**, after checking that JUnit 5 is configured in the Build Path.

### Programming concepts

- Classes and objects.
- Enumerations.
- Priority queues (`PriorityQueue`).
- The `Comparator` interface and custom ordering.
- Serialization and file persistence.
- Unit testing with JUnit 5.

### Project structure

**Package**

- `it.unibs.fp.Ascensore`

**Main files and folders**

- `src/` – Java source code and test classes.
- `doc/` – generated Javadoc documentation.
- `Diagramma UML delle classi.pdf` – UML class diagram.
- `.project` and `.classpath` – Eclipse configuration.
- `.settings/` – Eclipse project settings, if present.
- `bin/` and compiled `.class` files are not included; they are regenerated during compilation.

### Dependencies and libraries

- Depends on the Eclipse project `UniBSFpLib`, package `it.unibs.fp.mylib`, used for input, menus, random extraction and file handling.
- The `.classpath` includes the JUnit 5 container for running tests.

### Development environment

- Language: Java.
- IDE: Eclipse.
- Eclipse project: `Ascensore`.

### Importing into Eclipse

1. Open Eclipse and select a workspace.
2. Select **File → Import… → General → Existing Projects into Workspace**.
3. Choose the root folder of the `Java Programming-Exercises` repository.
4. Select `ES11_Ascensore ` and complete the import.
5. Import `UniBSFpLib` into the same workspace and check the Build Path reference.

### Building and running

1. Make sure a JRE/JDK is configured and `UniBSFpLib` is available in the Build Path.
2. Open `src/it/unibs/fp/Ascensore` and locate `Main.java`.
3. Right-click `Main.java` and select **Run As → Java Application**.
4. To run the tests, select a `Tester...` class and choose **Run As → JUnit Test**, after configuring JUnit 5.


