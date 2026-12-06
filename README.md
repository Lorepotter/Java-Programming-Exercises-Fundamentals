# Java Programming Exercises Collection
## Versione Italiana

### Fondamenti di Programmazione - linguaggio Java

### Descrizione

Questa repository raccoglie esercizi e progetti sviluppati in linguaggio **Java** durante il corso universitario di **Fondamenti di Programmazione**. I progetti sono stati realizzati utilizzando l'ambiente di sviluppo **Eclipse** e sono organizzati in cartelle indipendenti, ciascuna corrispondente a un progetto Eclipse.

La raccolta documenta esercizi relativi alla programmazione procedurale e a oggetti, alla modellazione di classi, alla gestione di collezioni, all'interazione da console, alla persistenza dei dati e alla simulazione di semplici sistemi.

### Informazioni sul corso

• **Università:** Università degli Studi di Brescia (UniBS)  
• **Corso di laurea:** Ingegneria delle Tecnologie per l'Impresa Digitale  
• **Insegnamento:** Fondamenti di Programmazione  
• **Anno accademico:** 2023/2024  
• **Periodo:** Primo anno - Secondo semestre  
• **Linguaggio:** Java  
• **Ambiente di sviluppo:** Eclipse

### Struttura della repository

La repository contiene i progetti Java e la libreria di supporto distribuita dai docenti:

```text
Java Programming-Exercises/
├── README.md
├── .gitignore
├── UniBSFpLib/
│   ├── src/
│   ├── .project
│   └── .classpath
├── ES01_CuoriSolitari/
├── ES02_PuntiRette/
├── ES03_Pip/
├── ES04_Tamagotchi/
├── ES05_Libretto/
├── ES06_FigureGeometriche/
├── ES07_TamagotchiZoo/
├── ES08_PolveriSottili/
├── ES09_ArchivioCD/
├── ES10_TitoliAzionari/
└── ES11_Ascensore/
```

Ogni cartella `ESxx_NOMEPROGETTO` contiene il relativo progetto Eclipse, il codice sorgente nella cartella `src` e un README dedicato. Dove presenti nell'archivio originale, sono stati mantenuti anche documenti e file di supporto utili.

### Elenco dei progetti

| N. | Progetto | Descrizione |
|---:|---|---|
| 01 | [CuoriSolitari](ES01_CuoriSolitari/README.md) | Piccola applicazione che acquisisce pseudonimo, età e sesso di due profili e verifica se sono affini. La compatibilità richiede sesso diverso e differenza di età inferiore a 15 anni. |
| 02 | [PuntiRette](ES02_puntiRette/README.md) | Programma geometrico che acquisisce due punti del piano cartesiano e determina l’equazione della retta che li attraversa, gestendo anche il caso di retta verticale. |
| 03 | [Pip](ES03_Pip/README.md) | Programma interattivo che crea un personaggio chiamato Pip, ne registra posizione iniziale e tempo di vita e consente di spostarlo tramite variazioni delle coordinate. Calcola la distanza percorsa e aggiorna il tempo di vita. |
| 04 | [Tamagotchi](ES04_Tamagotchi/README.md) | Simulazione di un Tamagotchi con nome, sazietà e soddisfazione. L’utente può dare biscotti o carezze; i parametri cambiano e il programma mostra se il Tamagotchi è felice, triste o morto secondo le condizioni implementate. |
| 05 | [Libretto](ES05_Libretto/README.md) | Gestione di un libretto universitario: inserimento, ricerca, visualizzazione ed eliminazione degli esami, calcolo della media ponderata e selezione degli esami in base al voto. |
| 06 | [FigureGeometriche](ES06_FigureGeometriche/README.md) | Applicazione per creare e visualizzare figure geometriche (rettangolo, quadrato e cerchio), mostrando area e perimetro. Le figure condividono una classe astratta con i metodi di calcolo. |
| 07 | [TamagotchiZoo](ES07_TamagotchiZoo/README.md) | Estensione della simulazione Tamagotchi a uno zoo con più esemplari e tre tipologie: classico, triste e gordo. Gli esemplari vengono creati casualmente; biscotti e carezze sono distribuiti e gli esemplari morti vengono rimossi. |
| 08 | [PolveriSottili](ES08_PolveriSottili/README.md) | Applicazione per inserire i valori di polveri sottili rilevati in una settimana di un determinato anno e verificare il rispetto dei limiti indicati nel programma: valore massimo inferiore a 75 e valore medio inferiore a 50. |
| 09 | [ArchivioCD](ES09_AarchivioCD/README.md) | Archivio di CD musicali: inserimento di CD e relativi brani, ricerca per titolo, eliminazione con conferma, estrazione casuale di un brano e visualizzazione dell’archivio. |
| 10 | [TitoliAzionari](ES10_TitoliAzionari/README.md) | Simulazione di un portafoglio azionario. Consente di gestire un elenco di titoli, comporre un portafoglio tramite lotti di azioni, calcolarne il valore e simulare variazioni giornaliere dei prezzi. Utilizza la serializzazione per salvare e caricare dati da file. |
| 11 | [Ascensore](ES11_Ascensore/README.md) | Simulazione testuale di un ascensore. Permette di impostare i parametri manualmente, caricarli da file oppure generare un insieme di valori casuali; gestisce chiamate, passeggeri, direzione e spostamenti. Include classi di test JUnit 5 e documentazione Javadoc generata. |

### Libreria di supporto UniBSFpLib

La cartella [`UniBSFpLib`](UniBSFpLib/README.md) contiene il progetto Eclipse della libreria `it.unibs.fp.mylib`, fornita a supporto delle esercitazioni del corso.

La libreria mette a disposizione classi riutilizzabili per:
- acquisire e validare dati inseriti da tastiera (`InputDati`);
- creare menu testuali (`MyMenu`);
- effettuare estrazioni casuali (`EstrazioniCasuali` e `NumeriCasuali`);
- formattare stringhe (`BelleStringhe`);
- salvare e caricare oggetti tramite serializzazione (`ServizioFile`).

Diversi progetti fanno riferimento al progetto Eclipse `/UniBSFpLib` nel proprio file `.classpath`. Per questo motivo è opportuno importare anche la libreria nello stesso workspace Eclipse dei progetti che la utilizzano. Il progetto `Pip` non presenta questa dipendenza nel proprio `.classpath`.

### Tecnologie e strumenti

- **Java** – linguaggio utilizzato per lo sviluppo.
- **Eclipse IDE** – ambiente di sviluppo e gestione dei progetti.
- **JUnit 5** – utilizzato dal progetto `Ascensore` per le classi di test presenti nel sorgente.
- **Javadoc** – documentazione HTML generata presente nel progetto `Ascensore`.

La versione esatta di Java non è indicata in modo uniforme nei file consegnati; Eclipse utilizzerà il JRE/JDK configurato nel workspace. Per il progetto `Ascensore` è inoltre necessario che sia disponibile il supporto JUnit 5.

### Importazione dei progetti in Eclipse

1. Clonare o scaricare la repository sul computer.
2. Avviare Eclipse e selezionare il workspace desiderato.
3. Aprire **File → Import… → General → Existing Projects into Workspace**.
4. Selezionare come directory principale la cartella della repository.
5. Nell'elenco dei progetti individuati, selezionare `UniBSFpLib` e i progetti che si desidera importare.
6. Confermare con **Finish** e attendere la compilazione automatica.

È consigliato importare `UniBSFpLib` insieme ai progetti che la utilizzano. I riferimenti nel `.classpath` sono configurati con il nome del progetto Eclipse `UniBSFpLib`.

### Compilazione ed esecuzione

I progetti sono configurati come progetti Java Eclipse. Dopo l'importazione:

1. Verificare che il JRE/JDK sia configurato in **Project → Properties → Java Build Path**.
2. Verificare la presenza della libreria `UniBSFpLib` nel workspace per i progetti che la richiedono.
3. Aprire la classe `Main.java` del progetto desiderato.
4. Selezionare **Run As → Java Application**.

Per eseguire i test del progetto `Ascensore`, configurare JUnit 5 e utilizzare **Run As → JUnit Test** sulle classi `Tester...`.

### Documentazione e file inclusi

- I sorgenti Java e i file di configurazione Eclipse sono mantenuti.
- La cartella `bin` e i file `.class` compilati non sono inclusi: vengono rigenerati da Eclipse durante la compilazione.
- La documentazione Javadoc già presente nel progetto `Ascensore` è mantenuta nella cartella `doc`.
- Il file `Elenco Titoli.txt` del progetto `TitoliAzionari` è mantenuto perché fa parte dei file dati forniti con il progetto.
- Le impostazioni `.settings` presenti nei progetti sono conservate.
- La cartella `.metadata` del workspace Eclipse non fa parte della repository.

### Note

I README descrivono il comportamento ricavato dai sorgenti e dai file inclusi negli archivi ricevuti. I progetti sono mantenuti separati e non sono stati fusi in un'unica applicazione.

## English Version

### Fundamentals of Programming - Java Language

### Description

This repository collects exercises and projects developed in **Java** for the university course **Fundamentals of Programming**. The projects were created using the **Eclipse** development environment and are organized into independent folders, each corresponding to an Eclipse project.

The collection covers object-oriented programming, class modelling, collections, console interaction, data persistence and the simulation of simple systems.

### Course information

• **University:** University of Brescia (UniBS)  
• **Degree programme:** Digital Business Technologies Engineering  
• **Course:** Fundamentals of Programming  
• **Academic year:** 2023/2024  
• **Period:** First year - Second semester  
• **Language:** Java  
• **Development environment:** Eclipse

### Repository structure

The repository contains the Java projects and the support library provided by the course instructors:

```text
Java Programming-Exercises/
├── README.md
├── .gitignore
├── UniBSFpLib/
│   ├── src/
│   ├── .project
│   └── .classpath
├── ES01_CuoriSolitari/
├── ES02_PuntiRette/
├── ES03_Pip/
├── ES04_Tamagotchi/
├── ES05_Libretto/
├── ES06_FigureGeometriche/
├── ES07_TamagotchiZoo/
├── ES08_PolveriSottili/
├── ES09_ArchivioCD/
├── ES10_TitoliAzionari/
└── ES11_Ascensore/
```

Each `ESxx_PROJECTNAME` folder contains the corresponding Eclipse project, its Java source code in `src`, and a dedicated README. Useful documentation and support files supplied with the original archives have also been retained.

### Project list

| No. | Project | Description |
|---:|---|---|
| 01 | [CuoriSolitari](ES01_CuoriSolitari/README.md) | A small application that reads the nickname, age and sex of two profiles and checks whether they are compatible. Compatibility requires different sexes and an age difference of less than 15 years. |
| 02 | [PuntiRette](ES02_PuntiRette/README.md) | Geometry program that reads two points in the Cartesian plane and determines the equation of the line passing through them, including the vertical-line case. |
| 03 | [Pip](ES03_Pip/README.md) | Interactive program that creates a character named Pip, records its initial position and lifetime, and lets the user move it by changing its coordinates. It calculates travelled distance and updates lifetime. |
| 04 | [Tamagotchi](ES04_Tamagotchi/README.md) | Simulation of a Tamagotchi with a name, fullness and satisfaction levels. The user can give biscuits or affection; the values change and the program reports whether the Tamagotchi is happy, sad or dead according to the implemented conditions. |
| 05 | [Libretto](ES05_Libretto/README.md) | University exam record management: add, search, display and remove exams, calculate the weighted average, and select exams according to their grades. |
| 06 | [FigureGeometriche](ES06_FigureGeometriche/README.md) | Application to create and display geometric shapes (rectangle, square and circle), showing area and perimeter. The shapes share an abstract base class defining the calculation methods. |
| 07 | [TamagotchiZoo](ES07_TamagotchiZoo/README.md) | Extension of the Tamagotchi simulation to a zoo containing multiple pets and three types: classic, sad and gordo. Pets are created randomly; biscuits and affection are distributed, and dead pets are removed. |
| 08 | [PolveriSottili](ES08_PolveriSottili/README.md) | Application to enter particulate-matter measurements recorded during a week of a given year and check the limits defined in the program: maximum value below 75 and average value below 50. |
| 09 | [ArchivioCD](ES09_ArchivioCD/README.md) | Music CD catalogue: add CDs and their tracks, search by title, remove a CD after confirmation, randomly select a track, and display the catalogue. |
| 10 | [TitoliAzionari](ES10_TitoliAzionari/README.md) | Stock portfolio simulation. It manages a list of stocks, builds a portfolio from share lots, calculates its value, and simulates daily price changes. It uses serialization to save and load data from files. |
| 11 | [Ascensore](ES11_Ascensore/README.md) | Text-based elevator simulation. It supports manual configuration, loading configuration from a file, or generating random parameters; it manages calls, passengers, direction and movement. It includes JUnit 5 test classes and generated Javadoc. |

### UniBSFpLib support library

The [`UniBSFpLib`](UniBSFpLib/README.md) folder contains the Eclipse project for the `it.unibs.fp.mylib` library, provided to support the course exercises.

The library provides reusable classes for:
- reading and validating keyboard input (`InputDati`);
- creating text-based menus (`MyMenu`);
- generating random values (`EstrazioniCasuali` and `NumeriCasuali`);
- formatting strings (`BelleStringhe`);
- saving and loading objects through serialization (`ServizioFile`).

Several projects refer to the Eclipse project `/UniBSFpLib` in their `.classpath` files. Therefore, import this library into the same Eclipse workspace as the projects that depend on it. The `Pip` project does not declare this dependency in its `.classpath` file.

### Technologies and tools

- **Java** – programming language.
- **Eclipse IDE** – development environment and project management.
- **JUnit 5** – used by the `Ascensore` project for the test classes included in its source folder.
- **Javadoc** – generated HTML documentation included with the `Ascensore` project.

The exact Java version is not consistently specified in the supplied files; Eclipse will use the JRE/JDK configured in the workspace. The `Ascensore` project also requires JUnit 5 support.

### Importing the projects into Eclipse

1. Clone or download this repository to your computer.
2. Start Eclipse and select the desired workspace.
3. Open **File → Import… → General → Existing Projects into Workspace**.
4. Set the repository folder as the root directory.
5. Select `UniBSFpLib` and the projects you want to import from the detected-project list.
6. Click **Finish** and wait for Eclipse to build the projects.

Import `UniBSFpLib` together with the projects that depend on it. The `.classpath` references use the Eclipse project name `UniBSFpLib`.

### Building and running

The projects are configured as Eclipse Java projects. After importing:

1. Check that a JRE/JDK is configured under **Project → Properties → Java Build Path**.
2. Make sure `UniBSFpLib` is available in the workspace for projects that require it.
3. Open the selected project's `Main.java` class.
4. Select **Run As → Java Application**.

To run the tests in the `Ascensore` project, configure JUnit 5 and select **Run As → JUnit Test** on the `Tester...` classes.

### Documentation and included files

- Java source files and Eclipse project configuration files are retained.
- The `bin` folder and compiled `.class` files are not included because Eclipse regenerates them during compilation.
- The generated Javadoc documentation supplied with `Ascensore` is retained in its `doc` folder.
- The `Elenco Titoli.txt` data file supplied with `TitoliAzionari` is retained.
- Existing `.settings` folders are preserved.
- The Eclipse workspace `.metadata` folder is not part of this repository.

### Notes

The READMEs describe behaviour derived from the source code and files included in the supplied archives. The projects remain independent and have not been merged into a single application.


