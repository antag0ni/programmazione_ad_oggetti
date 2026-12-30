# Archivio Opere d'Arte

Un museo deve gestire le opere conservate nelle proprie sedi. Realizzare un'applicazione Java per registrare opere d'arte, cercarle tramite codice inventario e salvare l'intero archivio su file mediante serializzazione.

## Specifiche delle classi

### Classe `Opera`

La classe modella un'opera e contiene:

- `codiceInventario`: codice univoco dell'opera;
- `titolo`: titolo dell'opera;
- `annoAcquisizione`: anno di acquisizione da parte del museo.

Due opere, anche appartenenti a sottoclassi diverse, sono uguali se hanno lo stesso `codiceInventario`.

### Sottoclassi `Dipinto` e `Scultura`

`Dipinto` aggiunge l'attributo `tecnica`, mentre `Scultura` aggiunge l'attributo `materiale`. Le sottoclassi devono essere serializzabili insieme alla superclasse e ai rispettivi attributi.

### Classe `ArchivioOpere`

La classe deve incapsulare una collezione che consenta di cercare efficientemente un'opera tramite il codice inventario. Deve esporre i metodi per:

- aggiungere un'opera; se esiste gia un'opera con lo stesso codice, l'inserimento deve essere rifiutato senza sostituire quella presente;
- rimuovere un'opera dato il codice inventario;
- cercare e restituire un'opera dato il codice inventario, restituendo `null` se non esiste;
- rappresentare l'intero archivio tramite `toString()`, ordinando le opere per codice inventario;
- salvare l'intero oggetto `ArchivioOpere` su file;
- caricare da file un oggetto `ArchivioOpere` precedentemente salvato.

## Serializzazione

- L'archivio e gli oggetti contenuti devono poter essere serializzati; la serializzazione di `Opera` deve essere ereditata dalle sottoclassi.
- Salvare e caricare l'archivio come singolo oggetto usando stream a oggetti (`ObjectOutputStream` e `ObjectInputStream`). Non salvare i singoli campi manualmente e non usare CSV.
- I metodi di salvataggio e caricamento devono propagare le eccezioni di I/O; il caricamento deve inoltre dichiarare l'eventuale `ClassNotFoundException`.
- Dopo il caricamento, l'archivio deve contenere le stesse opere dell'originale e mantenerne il comportamento.

## Vincoli

- Rispettare Java 8.
- Non modificare `TestMain.java`.
- I costruttori, gli attributi, i getter e i metodi `toString()` sono forniti. Completare le sezioni indicate nei sorgenti.
- Le implementazioni valide possono usare collezioni diverse, se rispettano le specifiche.

## Output atteso

L'esecuzione di `TestMain` deve mostrare gli esiti delle operazioni di inserimento, ricerca e rimozione, l'archivio ordinato, e un archivio importato uguale a quello salvato. In particolare:

```text
--- Inserimento opere ---
true
true
true
true
Duplicato rifiutato: true

Ricerca per codice inventario:
Codice inventario: OP-102
Titolo: La forma del vento
Anno acquisizione: 2018
Tecnica: Olio su tela

Rimozione OP-103: true

--- Archivio corrente ---
Archivio opere:
Codice inventario: OP-100
Titolo: Studio di luce
Anno acquisizione: 2020

Codice inventario: OP-101
Titolo: Figure in blu
Anno acquisizione: 2019
Tecnica: Tempera

Codice inventario: OP-102
Titolo: La forma del vento
Anno acquisizione: 2018
Tecnica: Olio su tela

--- Archivio caricato ---
Archivio opere:
Codice inventario: OP-100
Titolo: Studio di luce
Anno acquisizione: 2020

Codice inventario: OP-101
Titolo: Figure in blu
Anno acquisizione: 2019
Tecnica: Tempera

Codice inventario: OP-102
Titolo: La forma del vento
Anno acquisizione: 2018
Tecnica: Olio su tela

Archivi uguali: true
```
