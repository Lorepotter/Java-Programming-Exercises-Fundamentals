# ES10_TitoliAzionari

## Versione Italiana

### Descrizione

Simulazione da console di un piccolo sistema di gestione di titoli azionari e di un portafoglio. Il programma mantiene un elenco di titoli con il relativo valore, consente di creare lotti di azioni possedute e simula variazioni giornaliere casuali delle quotazioni. Elenco dei titoli e portafoglio possono essere salvati su file e ricaricati nelle esecuzioni successive.

### Funzionamento del programma

- All'avvio il programma verifica se sono disponibili i file `Elenco Titoli.txt` e `Portafoglio Azionario.txt` e chiede se caricare i dati precedentemente salvati. Il caricamento è possibile quando entrambi i file richiesti sono presenti.
- Il menu principale permette di verificare l'esistenza dei file, eliminarli, gestire l'elenco dei titoli, comporre il portafoglio e avviare la simulazione giornaliera.
- La gestione dell'elenco consente di aggiungere uno o più titoli, inserendo nome e valore iniziale, e di visualizzare i titoli registrati. L'elenco viene salvato nel file dedicato.
- La composizione del portafoglio richiede un nome e permette di definire il numero di azioni possedute per ciascun titolo disponibile, creando oggetti `LottoPosseduto`. Se si è caricato un portafoglio esistente, vengono richiesti i lotti mancanti senza duplicare quelli già presenti.
- La visualizzazione del portafoglio mostra i lotti e le quantità possedute. Il valore complessivo viene calcolato sommando, per ogni lotto, numero di azioni moltiplicato per il valore corrente del titolo.
- La simulazione giornaliera aggiorna casualmente il valore dei titoli: la variazione è composta da una componente intera compresa tra -20 e +20 e da una componente decimale non negativa. I valori sono mantenuti entro il limite minimo 0 e massimo 100 previsto dal codice.
- Per ogni giornata simulata il programma può mostrare il valore iniziale e quello finale del portafoglio, permettendo di proseguire la simulazione o terminarla secondo le opzioni del menu. Al termine vengono salvati nuovamente elenco e portafoglio.
- Le funzioni di salvataggio e caricamento utilizzano la libreria `UniBSFpLib` e la serializzazione degli oggetti.

### Dati richiesti in input

Nomi e valori iniziali dei titoli; nome del portafoglio; numero di azioni per ciascun titolo; scelta di caricare i file, gestire elenco/portafoglio e proseguire o interrompere la simulazione.

### Output e risultati

Elenco titoli, composizione e valore del portafoglio, variazioni giornaliere simulate, valori del portafoglio prima/dopo gli aggiornamenti e file persistenti aggiornati.

### Classi e responsabilità

`Main` orchestra menu, caricamento e simulazione; `ElencoTitoli` gestisce i titoli disponibili; `TitoloAzionario` rappresenta una quotazione e la sua variazione casuale; `Portafoglio` gestisce i lotti, il valore complessivo e la persistenza; `LottoPosseduto` associa un titolo al numero di azioni possedute.

### Concetti di programmazione applicati

- Classi e oggetti
- Collezioni e associazione tra oggetti
- Serializzazione e persistenza su file
- Generazione casuale
- Calcolo del valore di un portafoglio
- Menu annidati

### Struttura del progetto

**Package**

- `it/unibs/fp/TitoliAzionari`

**File sorgente Java**

- `ElencoTitoli.java`
- `LottoPosseduto.java`
- `Main.java`
- `Portafoglio.java`
- `TitoloAzionario.java`

### Dipendenze e librerie

- Utilizza la libreria didattica `UniBSFpLib` (package `it.unibs.fp.mylib`) per funzionalità di input, menu, estrazioni casuali e/o gestione dei file, secondo le classi effettivamente importate.

- Il progetto utilizza le impostazioni Eclipse presenti nei file `.project` e `.classpath`.

### Ambiente di sviluppo

- Linguaggio: Java.
- IDE: Eclipse.
- Progetto: `ES10_TitoliAzionari `.

### Importazione in Eclipse

1. Aprire Eclipse e selezionare il workspace.
2. Selezionare **File → Import… → General → Existing Projects into Workspace**.
3. Indicare la cartella principale della repository `Java Programming-Exercises`.
4. Selezionare il progetto `ES10_TitoliAzionari ` e completare l'importazione.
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

Console simulation of a small stock-management and portfolio system. The application maintains a list of stocks and their values, allows the user to create holdings and simulates random daily price changes. Both the stock list and the portfolio can be saved to files and loaded in later sessions.

### Program operation

- At startup, the application checks for `Elenco Titoli.txt` and `Portafoglio Azionario.txt` and asks whether previously saved data should be loaded. Loading is available when both required files exist.
- The main menu allows the user to check whether the files exist, delete them, manage the stock list, build the portfolio and start the daily simulation.
- Stock-list management allows one or more stocks to be added by entering a name and initial value, and allows the registered stocks to be displayed. The list is saved to its dedicated file.
- Portfolio creation asks for a name and allows the user to define the number of shares held for each available stock, creating `LottoPosseduto` objects. When an existing portfolio has been loaded, missing holdings are requested without duplicating holdings already present.
- Displaying the portfolio shows its holdings and quantities. The total value is calculated by summing, for each holding, the number of shares multiplied by the current stock value.
- The daily simulation randomly updates stock values: the change consists of an integer component from -20 to +20 and a non-negative decimal component. Values are kept within the minimum 0 and maximum 100 limits specified in the code.
- For each simulated day, the program can display the portfolio's initial and final values and lets the user continue or stop the simulation through the menu options. The stock list and portfolio are saved again at the end.
- Saving and loading use the `UniBSFpLib` library and object serialization.

### Required input

Stock names and initial values; portfolio name; number of shares for each stock; choices about loading files, managing the list/portfolio and continuing or stopping the simulation.

### Output and results

Stock list, portfolio composition and value, simulated daily changes, portfolio values before and after updates and updated persistent files.

### Classes and responsibilities

`Main` coordinates menus, loading and simulation; `ElencoTitoli` manages available stocks; `TitoloAzionario` represents a stock quote and its random change; `Portafoglio` manages holdings, total value and persistence; `LottoPosseduto` associates a stock with the number of shares owned.

### Programming concepts

- Classi e oggetti
- Collezioni e associazione tra oggetti
- Serializzazione e persistenza su file
- Generazione casuale
- Calcolo del valore di un portafoglio
- Menu annidati

### Project structure

**Packages**

- `it/unibs/fp/TitoliAzionari`

**Java source files**

- `ElencoTitoli.java`
- `LottoPosseduto.java`
- `Main.java`
- `Portafoglio.java`
- `TitoloAzionario.java`

### Dependencies and libraries

- Uses the teaching library `UniBSFpLib` (package `it.unibs.fp.mylib`) for input, menu, random extraction and/or file-handling utilities, according to the classes imported by the source files.

- The project uses the Eclipse configuration files `.project` and `.classpath`.

### Development environment

- Language: Java.
- IDE: Eclipse.
- Project: `ES10_TitoliAzionari `.

### Importing into Eclipse

1. Open Eclipse and select the workspace.
2. Select **File → Import… → General → Existing Projects into Workspace**.
3. Choose the root folder of the `Java Programming-Exercises` repository.
4. Select the `ES10_TitoliAzionari ` project and complete the import.
5. If the project uses `UniBSFpLib`, import that project into the same workspace and check the Build Path reference.

### Building and running

1. Make sure a JRE/JDK is configured and all dependencies are resolved.
2. Open the package listed above under `src`.
3. Locate `Main.java`.
4. Right-click `Main.java` and select **Run As → Java Application**.
5. Follow the prompts and options displayed in the console.


