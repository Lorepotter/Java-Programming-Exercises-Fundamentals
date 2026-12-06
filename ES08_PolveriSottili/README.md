# ES08_PolveriSottili

## Versione Italiana

### Descrizione

Programma per registrare e valutare i livelli di polveri sottili rilevati durante una settimana. L'utente indica anno e numero della settimana, inserisce i sette valori giornalieri da lunedì a domenica e il programma calcola il valore massimo e la media settimanale, confrontandoli con i limiti configurati nell'applicazione.

### Funzionamento del programma

- All'avvio vengono mostrati lo scopo del programma e i limiti di riferimento: valore massimo strettamente inferiore a 75 e valore medio strettamente inferiore a 50.
- Dal menu si avvia l'inserimento dei dati. Vengono richiesti l'anno (tra 2000 e 2100) e il numero della settimana (da 1 a 53).
- Il programma richiede quindi un valore non negativo per ciascuno dei sette giorni, dal lunedì alla domenica. I dati sono memorizzati nell'array della settimana.
- Terminato l'inserimento, vengono stampati tutti i valori giornalieri associati alla settimana e all'anno indicati.
- Il metodo di calcolo del massimo individua il valore giornaliero più alto e verifica se supera 75. Il metodo della media somma i sette valori e calcola la media intera, verificando se supera 50.
- Infine vengono visualizzati il massimo, la media e i messaggi che indicano separatamente se ciascun limite è rispettato. Se entrambi sono rispettati, viene mostrato anche un messaggio complessivo.

### Dati richiesti in input

Anno compreso tra 2000 e 2100, numero settimana compreso tra 1 e 53 e sette valori giornalieri di polveri sottili, ciascuno non negativo.

### Output e risultati

Riepilogo dei sette valori, valore massimo settimanale, media intera settimanale e risultato del confronto con le soglie 75 e 50.

### Classi e responsabilità

`Main` gestisce menu, acquisizione e verifica; `PolveriSottiliSettimana` memorizza i dati della settimana, calcola massimo e media e verifica il superamento dei limiti.

### Concetti di programmazione applicati

- Classi e oggetti
- Array
- Cicli di acquisizione ed elaborazione
- Calcolo di massimo e media
- Confronto con soglie

### Struttura del progetto

**Package**

- `it/unibs/fp/PolveriSottili`

**File sorgente Java**

- `Main.java`
- `PolveriSottiliSettimana.java`

### Dipendenze e librerie

- Utilizza la libreria didattica `UniBSFpLib` (package `it.unibs.fp.mylib`) per funzionalità di input, menu, estrazioni casuali e/o gestione dei file, secondo le classi effettivamente importate.

- Il progetto utilizza le impostazioni Eclipse presenti nei file `.project` e `.classpath`.

### Ambiente di sviluppo

- Linguaggio: Java.
- IDE: Eclipse.
- Progetto: `ES08_PolveriSottili `.

### Importazione in Eclipse

1. Aprire Eclipse e selezionare il workspace.
2. Selezionare **File → Import… → General → Existing Projects into Workspace**.
3. Indicare la cartella principale della repository `Java Programming-Exercises`.
4. Selezionare il progetto `ES08_PolveriSottili ` e completare l'importazione.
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

Program for recording and evaluating particulate matter measurements collected over one week. The user enters the year and week number, then provides the seven daily values from Monday to Sunday. The program calculates the weekly maximum and average and compares them with the limits configured in the application.

### Program operation

- At startup, the program explains its purpose and displays the reference limits: the maximum value must be strictly below 75 and the average value must be strictly below 50.
- From the menu, the user starts data entry. The program requests the year (from 2000 to 2100) and the week number (from 1 to 53).
- It then requests a non-negative particulate matter value for each of the seven days, from Monday to Sunday. Values are stored in the week's array.
- After data entry, all daily values are displayed together with the selected week and year.
- The maximum calculation finds the highest daily value and checks whether it exceeds 75. The average calculation sums the seven values, computes the integer average and checks whether it exceeds 50.
- Finally, the maximum, average and separate messages indicating whether each limit is respected are displayed. If both limits are respected, an additional overall message is shown.

### Required input

Year from 2000 to 2100, week number from 1 to 53 and seven non-negative daily particulate matter values.

### Output and results

Summary of the seven values, weekly maximum, integer weekly average and comparison results against the thresholds 75 and 50.

### Classes and responsibilities

`Main` handles the menu, input and checks; `PolveriSottiliSettimana` stores the week's data, calculates maximum and average and checks whether the limits are exceeded.

### Programming concepts

- Classi e oggetti
- Array
- Cicli di acquisizione ed elaborazione
- Calcolo di massimo e media
- Confronto con soglie

### Project structure

**Packages**

- `it/unibs/fp/PolveriSottili`

**Java source files**

- `Main.java`
- `PolveriSottiliSettimana.java`

### Dependencies and libraries

- Uses the teaching library `UniBSFpLib` (package `it.unibs.fp.mylib`) for input, menu, random extraction and/or file-handling utilities, according to the classes imported by the source files.

- The project uses the Eclipse configuration files `.project` and `.classpath`.

### Development environment

- Language: Java.
- IDE: Eclipse.
- Project: `ES08_PolveriSottili `.

### Importing into Eclipse

1. Open Eclipse and select the workspace.
2. Select **File → Import… → General → Existing Projects into Workspace**.
3. Choose the root folder of the `Java Programming-Exercises` repository.
4. Select the `ES08_PolveriSottili ` project and complete the import.
5. If the project uses `UniBSFpLib`, import that project into the same workspace and check the Build Path reference.

### Building and running

1. Make sure a JRE/JDK is configured and all dependencies are resolved.
2. Open the package listed above under `src`.
3. Locate `Main.java`.
4. Right-click `Main.java` and select **Run As → Java Application**.
5. Follow the prompts and options displayed in the console.


