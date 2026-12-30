# Gestionale del Laboratorio

Un centro di ricerca necessita di un'applicazione Java per gestire le attrezzature presenti nei propri laboratori.

## Specifiche delle classi

### Classe `Attrezzatura`

La classe `Attrezzatura` modella le caratteristiche comuni a tutte le attrezzature mediante i seguenti attributi:

- `codiceInventario`: codice univoco dell'attrezzatura;
- `nome`: nome dell'attrezzatura;
- `annoAcquisizione`: anno di acquisizione.

Scegliere i tipi dei dati in accordo al codice fornito.

Due attrezzature, considerando anche le sottoclassi, sono uguali se hanno lo stesso `codiceInventario`.

La classe deve rendere disponibili i getter per tutti gli attributi e sovrascrivere opportunamente `equals`, `hashCode` e `toString`.

### Sottoclassi `Microscopio` e `Bilancia`

Le sottoclassi sono gia presenti nel codice fornito e aggiungono:

- `Microscopio` -> `ingrandimentoMassimo` (intero);
- `Bilancia` -> `portataMassima` (in grammi).

I metodi getter delle sottoclassi sono gia implementati.

### Classe `GestoreAttrezzature`

Incapsulare una opportuna collezione che consenta il recupero efficiente di un'attrezzatura a partire dal codice inventario.

La classe deve esporre i metodi necessari a:

- aggiungere un'attrezzatura con un metodo `void`; se il codice inventario esiste gia, l'inserimento deve essere rifiutato;
- rimuovere un'attrezzatura con un metodo `void` dato il codice inventario;
- cercare e restituire un'attrezzatura dato il codice inventario;
- rappresentare l'intero inventario tramite `toString`, visitando le attrezzature presenti;
- esportare l'inventario su file CSV con separatore `;`;
- importare l'inventario dal file CSV esportato.

Il formato di ogni riga deve essere:

`tipologia;codiceInventario;nome;annoAcquisizione;attributoSpecifico`

Nel campo `tipologia` usare il nome semplice della classe restituito da `getClass().getSimpleName()`.

Per `Attrezzatura` usare `-1` come attributo specifico. Per `Microscopio` usare l'ingrandimento massimo e per `Bilancia` usare la portata massima.

Lettura e scrittura devono essere gestite con stream a carattere. Eccezioni di I/O e `IOException` devono essere gestite internamente mediante `try-with-resources`; i metodi non devono dichiarare `throws`.

Completare tutte le parti contrassegnate con `"??"` o con commenti `Completare`.

## Vincoli

- Rispettare Java 8: non usare API, costrutti o metodi introdotti dopo Java 8.
- Non modificare `TestMain.java`, `Utility.java`, `Microscopio.java` o `Bilancia.java`.
- Le implementazioni valide possono usare collezioni diverse, se rispettano le specifiche.

## Output atteso

L'esecuzione di `TestMain` deve produrre un risultato coerente con:

```text
--- Inserimento attrezzature ---
Ricerca per codice inventario:
Codice inventario: LAB-203
Nome: Microscopio Zenit
Anno acquisizione: 2022
Ingrandimento massimo: 1000

=== Inventario laboratorio ===
Codice inventario: LAB-200
Nome: Tavolo ottico
Anno acquisizione: 2019

Codice inventario: LAB-201
Nome: Bilancia Analitica
Anno acquisizione: 2021
Portata massima (g): 500

Codice inventario: LAB-203
Nome: Microscopio Zenit
Anno acquisizione: 2022
Ingrandimento massimo: 1000

Stampa file CSV
Attrezzatura;LAB-200;Tavolo ottico;2019;-1
Bilancia;LAB-201;Bilancia Analitica;2021;500
Microscopio;LAB-203;Microscopio Zenit;2022;1000

=== Inventario importato ===
Codice inventario: LAB-200
Nome: Tavolo ottico
Anno acquisizione: 2019

Codice inventario: LAB-201
Nome: Bilancia Analitica
Anno acquisizione: 2021
Portata massima (g): 500

Codice inventario: LAB-203
Nome: Microscopio Zenit
Anno acquisizione: 2022
Ingrandimento massimo: 1000
```
