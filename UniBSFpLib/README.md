# UniBSFpLib

## Descrizione

`UniBSFpLib` è una libreria Java di supporto utilizzata in diversi esercizi del corso. Il package delle classi è `it.unibs.fp.mylib`. La libreria fornisce metodi riutilizzabili per l'interazione da console, la creazione di menu, le estrazioni casuali, la formattazione di stringhe e la gestione di file tramite serializzazione.

## Classi disponibili

| Classe | Funzionalità |
|---|---|
| `InputDati` | Lettura e validazione di stringhe, caratteri, interi, numeri decimali e risposte sì/no da console. |
| `MyMenu` | Visualizzazione di un menu testuale e acquisizione della scelta dell'utente. |
| `EstrazioniCasuali` | Estrazione di numeri interi casuali in un intervallo inclusivo. |
| `NumeriCasuali` | Estrazione di numeri interi e decimali casuali in intervalli specificati. |
| `BelleStringhe` | Formattazione di stringhe, inclusi allineamento, centratura e cornici. |
| `ServizioFile` | Salvataggio e caricamento di singoli oggetti tramite serializzazione Java. |

## Utilizzo nei progetti

I progetti che utilizzano questa libreria la referenziano nel file `.classpath` tramite il nome del progetto Eclipse `/UniBSFpLib`. Per risolvere la dipendenza, importare `UniBSFpLib` nello stesso workspace dei progetti applicativi.

## Struttura

```text
UniBSFpLib/
├── .project
├── .classpath
└── src/
    └── it/unibs/fp/mylib/
        ├── BelleStringhe.java
        ├── EstrazioniCasuali.java
        ├── InputDati.java
        ├── MyMenu.java
        ├── NumeriCasuali.java
        └── ServizioFile.java
```

## Ambiente

- Linguaggio: Java.
- IDE: Eclipse.
- Package: `it.unibs.fp.mylib`.

## English version

# UniBSFpLib

## Description

`UniBSFpLib` is a Java support library used by several course exercises. Its classes belong to the `it.unibs.fp.mylib` package. The library provides reusable methods for console interaction, text menus, random number generation, string formatting and file handling through Java serialization.

## Available classes

| Class | Functionality |
|---|---|
| `InputDati` | Reads and validates strings, characters, integers, decimal numbers and yes/no answers from the console. |
| `MyMenu` | Displays a text-based menu and reads the user's selection. |
| `EstrazioniCasuali` | Generates random integers within an inclusive range. |
| `NumeriCasuali` | Generates random integers and decimal numbers within specified ranges. |
| `BelleStringhe` | Formats strings, including alignment, centering and framing. |
| `ServizioFile` | Saves and loads individual objects using Java serialization. |

## Use by the projects

Projects that use this library reference it in their `.classpath` file through the Eclipse project name `/UniBSFpLib`. To resolve this dependency, import `UniBSFpLib` into the same workspace as the application projects.

## Structure

```text
UniBSFpLib/
├── .project
├── .classpath
└── src/
    └── it/unibs/fp/mylib/
        ├── BelleStringhe.java
        ├── EstrazioniCasuali.java
        ├── InputDati.java
        ├── MyMenu.java
        ├── NumeriCasuali.java
        └── ServizioFile.java
```

## Environment

- Language: Java.
- IDE: Eclipse.
- Package: `it.unibs.fp.mylib`.
