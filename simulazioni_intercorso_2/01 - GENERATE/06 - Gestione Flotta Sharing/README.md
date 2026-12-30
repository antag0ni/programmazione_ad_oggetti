# Gestione Flotta Sharing

Una piattaforma di mobilita condivisa deve gestire una flotta di veicoli elettrici. Realizzare un'applicazione Java per registrare i veicoli disponibili, cercarli e esportarne l'inventario.

## Specifiche delle classi

### Classe `VeicoloNoleggio`

La classe deve modellare le caratteristiche comuni a tutti i veicoli mediante gli attributi:

- `codiceVeicolo`: intero positivo;
- `modello`: nome del modello;
- `caricaMassima`: autonomia massima in km;
- `annoImmissione`: anno di immissione in flotta.

Scegliere i tipi dei dati in accordo al codice fornito.

Due veicoli, considerando anche le sottoclassi, sono uguali se hanno lo stesso `codiceVeicolo`.

La classe deve rendere disponibili i getter per tutti gli attributi e deve definire un metodo `effettuaControllo()` che mostra a schermo un messaggio coerente con il tipo di veicolo. Le sottoclassi devono specializzare tale metodo.

### Sottoclassi `BiciclettaElettrica` e `MonopattinoElettrico`

Le sottoclassi modellano due tipologie di veicolo gia presenti nel codice fornito:

- `BiciclettaElettrica` aggiunge `numeroRapporti`;
- `MonopattinoElettrico` aggiunge `pressionePneumatici` (in bar).

I metodi getter delle sottoclassi sono gia implementati. L'attributo specifico non deve essere scritto nel CSV per il veicolo della superclasse.

## Classe `GestoreFlottaNoleggio`

Incapsulare una collezione che consenta il recupero efficiente di un veicolo a partire dal suo `codiceVeicolo`.

La classe deve esporre i metodi necessari a:

- aggiungere un veicolo alla flotta;
- rimuovere un veicolo dal codice;
- cercare e restituire un veicolo dal codice;
- visualizzare l'elenco della flotta tramite `toString`;
- esportare la flotta su file CSV con separatore `;`;
- importare la flotta dal file CSV.

Il formato di ogni riga del file deve essere:

`tipologia;codice;modello;caricaMassima;annoImmissione;attributoSpecifico`

Nel campo `tipologia` usare il nome semplice della classe restituito da `getClass().getSimpleName()`.

Per `VeicoloNoleggio` usare `-1` come attributo specifico. Per `BiciclettaElettrica` usare il numero di rapporti e per `MonopattinoElettrico` usare la pressione dei pneumatici.

Lettura e scrittura devono essere gestite con stream a carattere. La classe `Utility.leggiCSV` fornisce la stampa del file a terminale e non va modificata.

Completare tutte le parti contrassegnate con `"??"` o con commenti `Completare`.

## Vincoli

- Rispettare Java 8: non usare API, costrutti o metodi introdotti dopo Java 8.
- Non modificare `TestMain.java`, `Utility.java`, `BiciclettaElettrica.java` o `MonopattinoElettrico.java`.
- Implementazioni valide diverse da quella suggerita non sono penalizzate.

## Output atteso

L'esecuzione di `TestMain` deve produrre un risultato coerente con:

```text
--- Inizio controlli ---
Veicolo 1001: controllo generale
Veicolo 1002: controllo generale
Bicicletta 3001: controllo trasmissione
Monopattino 4001: controllo pneumatici
Bicicletta 3002: controllo trasmissione
--- Fine controlli ---

=== Flotta Sharing ===
Codice: 1001
Modello: UrbanoBase
Carica massima (km): 75
Anno immissione: 2022

Codice: 1002
Modello: UrbanoBase
Carica massima (km): 80
Anno immissione: 2023

Codice: 3001
Modello: BikeOne
Carica massima (km): 90
Anno immissione: 2021

Codice: 4001
Modello: ScootPro
Carica massima (km): 45
Anno immissione: 2024
```

Il file CSV esportato deve contenere tutte e sole le righe degli oggetti presenti nella flotta, con separatore `;`, per esempio:

```text
VeicoloNoleggio;1001;UrbanoBase;75;2022;-1
VeicoloNoleggio;1002;UrbanoBase;80;2023;-1
BiciclettaElettrica;3001;BikeOne;90;2021;9
MonopattinoElettrico;4001;ScootPro;45;2024;3.5
```
