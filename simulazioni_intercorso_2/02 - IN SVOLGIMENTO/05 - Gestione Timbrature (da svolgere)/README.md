# Gestione Timbrature Dipendenti

Un’azienda necessita di un sistema per gestire le timbrature dei dipendenti. Realizzare un applicativo per la gestione degli ingressi presso la struttura relativi ad ogni dipendente.

## Specifiche delle Classi

### Classe `TimbraturaDipendente`
* Deve contenere un reference a `Dipendente` e data ed orario della timbratura in ingresso.
* Bisogna prevedere una relazione d'ordine che si basa sulla data-ora di rilevazione.
* Rende disponibili i metodi di accesso in lettura delle suddette variabili di istanza.
* Sovrascrive opportunamente il metodo `toString()` di `Object`.

### Classe `Dipendente` (già implementata)
Si consideri già implementata la classe `Dipendente` con:
* Attributi: **Codice Fiscale**, **Cognome**, **Nome**.
* Relazione d’ordine naturale basata su **Codice Fiscale**.
* Metodi getter disponibili per tutti gli attributi: `getNome()`, `getCognome()`, `getCodiceFiscale()`.

### Classe `GestoreTimbrature`
Implementare una classe `GestoreTimbrature` che incapsuli una opportuna collezione che, dato il **Codice Fiscale** di un particolare dipendente, consenta il recupero efficiente delle timbrature ordinate per data-ora di ingresso. Tale collezione dovrà, inoltre, permettere di elencare tutte le timbrature rilevate presso l’azienda ordinandole dapprima per dipendente (ordinamento lessicografico rispetto al Codice Fiscale) e poi per data-orario di ingresso.

La classe deve gestire le seguenti operazioni:
- Registrare un nuovo ingresso di un dipendente.
- Ricercare e visualizzare le timbrature per un particolare dipendente (identificato dal Codice Fiscale) ordinato per orario di ingresso.
- Visualizzare l’elenco delle timbrature avvenute presso l’azienda ordinato per dipendente (in base all’ordinamento lessicografico del Codice Fiscale) e, per ogni dipendente, per orario di ingresso.
- Esportare su file l’elenco ordinato delle timbrature in ingresso per un determinato dipendente identificato dal Codice Fiscale che darà il nome al file.
- Leggere l’elenco delle accettazioni dal file di esportazione (il nome del file sarà dato dal Codice Fiscale del paziente).

> **Importante:** Lettura e scrittura da file devono essere gestite come **stream binari (NON serializzati)**.

## Note e Riferimenti
* Completare le zone contrassegnate con il codice necessario. *N.B. Non tutte le parti contrassegnate con i simboli `"??"` richiedono intervento.*
* Documentazione ufficiale Java 8: [Java SE 8 API](https://docs.oracle.com/javase/8/docs/api/index.html)

## Output Atteso
L'output prodotto dal `Main` di test fornito (da non modificare) deve essere coerente con il seguente:

```text
Elenco Timbrature: 
[Timbratura Dipendente
Codice fiscale=RSSMRC88I89
Cognome=Rossi
Nome=Marco
Data ingresso=2024-12-01T09:00
 
, Timbratura Dipendente
Codice fiscale=RSSMRC88I89
Cognome=Rossi
Nome=Marco
Data ingresso=2025-01-02T15:11
 
, Timbratura Dipendente
Codice fiscale=RSSMRC88I89
Cognome=Rossi
Nome=Marco
Data ingresso=2025-01-03T17:22
 
]
[Timbratura Dipendente
Codice fiscale=VRDSMN98K77
Cognome=Verdi
Nome=Simone
Data ingresso=2023-09-08T19:00
 
, Timbratura Dipendente
Codice fiscale=VRDSMN98K77
Cognome=Verdi
Nome=Simone
Data ingresso=2025-01-04T08:34
 
]
 
Ricerca per codice fiscale:
[Timbratura Dipendente
Codice fiscale=RSSMRC88I89
Cognome=Rossi
Nome=Marco
Data ingresso=2024-12-01T09:00
 
, Timbratura Dipendente
Codice fiscale=RSSMRC88I89
Cognome=Rossi
Nome=Marco
Data ingresso=2025-01-02T15:11
 
, Timbratura Dipendente
Codice fiscale=RSSMRC88I89
Cognome=Rossi
Nome=Marco
Data ingresso=2025-01-03T17:22
]
 
*** Scrittura/Lettura su file ***
RSSMRC88I89 Marco Rossi 2024-12-01T09:00
RSSMRC88I89 Marco Rossi 2025-01-02T15:11
RSSMRC88I89 Marco Rossi 2025-01-03T17:22
```