# Traccia d'Esame - Prova Finale (Esempio)

Un'azienda tecnologica sta sviluppando una famiglia di veicoli a guida autonoma nell'ambito dell'agricoltura di precisione. In particolare, vengono gestiti trattori da traino a guida autonoma capaci di esercitare funzioni specifiche per irrigare, imballare o seminare con l'aggiunta di opportune macchine agricole. 

È richiesto di realizzare un'applicazione Java per gestire un inventario di trattori, con le caratteristiche e le funzionalità delle diverse tipologie menzionate, progettando opportunamente la gerarchia delle classi. L'applicazione dovrà consentire l'esportazione e l'importazione dell'inventario mediante file testuale in formato **Comma-Separated Value (CSV)**.

---

## Specifiche delle Classi

### Classe `Trattore`
La classe `Trattore` modella le caratteristiche comuni a tutti i trattori da traino a guida autonoma mediante i seguenti attributi:
- `idTelaio`
- `modello`
- `peso` (in kg)
- `annoImmatricolazione`

Si scelgano i tipi di dato in accordo al codice fornito.

### Sottoclassi `Irrigatore` e `Imballatrice`
Le sottoclassi `Irrigatore` e `Imballatrice` modellano trattori da traino a cui è stata abbinata una macchina agricola per lo svolgimento delle funzioni specifiche. Esse aggiungono i seguenti attributi specifici:
- `Irrigatore` -> `numeroTestine`
- `Imballatrice` -> `numeroRulli`

Due trattori, considerando anche le sottoclassi, sono uguali se l'attributo `idTelaio` assume per entrambi lo stesso valore.

> **Nota:** Si assuma già fornita l'implementazione delle sottoclassi e si implementi la classe `Trattore` secondo le specifiche indicate.

---

### Classe `GestioneTrattoriGuidaAutonoma`
Realizzare una classe `GestioneTrattoriGuidaAutonoma` che incapsuli una opportuna collezione allo scopo di consentire il recupero efficiente delle informazioni per ogni trattore dato il suo `idTelaio`.

La classe, quindi, deve implementare i seguenti metodi:
- `?? aggiungiTrattore(...)` - Aggiungere un nuovo trattore all'inventario.
- `?? rimuoviTrattore(...)` - Rimuovere un trattore dall'inventario.
- `?? ricercaTrattore(...)` - Ricercare e restituire le informazioni per un particolare trattore (identificato dal proprio `idTelaio`).
- `?? toString(...)` - Visualizzare l'elenco dei trattori mediante visita dell'intera collezione.
- `?? esportaInventarioTrattori(...)` - Esportare su file l'inventario dei trattori nel formato:
  `tipologiaTrattore;idTelaio;modello;peso;annoImmatricolazione;attributoSpecifico`
  dove `attributoSpecifico` dipende dalla sottoclasse di `Trattore` come specificato sopra (inserire il valore `-1` nel caso della superclasse `Trattore`).
- `?? importaInventarioTrattori(...)` - Importare dal file di esportazione l'inventario dei trattori.

---

## Indicazioni Tecniche e Vincoli

- **Importante:** Lettura e scrittura da file devono essere gestite come **stream a carattere** in formato CSV (il carattere `;` viene considerato come separatore).
- **N.B.** Nel campo `tipologiaTrattore` inserire il nome della classe dell'oggetto corrispondente (`Trattore`, `Irrigatore` oppure `Imballatrice`). Si ricordi che è possibile ottenere tale informazione invocando il metodo `getSimpleName()` sull'oggetto di tipo `Class` restituito dal metodo `getClass()` ereditato dalla classe `Object`.
- Per leggere e stampare a schermo il contenuto del file CSV esportato, è disponibile il metodo statico `leggiCSV` della classe `Utility` (invocato all'interno del `main` di test).
- Completare le zone contrassegnate con il codice necessario.
- **N.B.** Non tutte le parti contrassegnate con i simboli `"??"` richiedono necessariamente intervento.
- Per accedere direttamente alla pagina della documentazione di Java 8 usare il seguente URL: [https://docs.oracle.com/javase/8/docs/api/index.html](https://docs.oracle.com/javase/8/docs/api/index.html)

---

## Output Atteso

L'output prodotto dalla classe `TestMain` fornita (da non modificare) deve essere coerente con il seguente frammento:

```text
Inizio Simulazione
Trattore ID: 13456
+ in azione...
Trattore ID: 54321
+ in azione...
Irrigatore ID: 773344
+ in azione...
Imballatrice ID: 223344
+ in azione...
Imballatrice ID: 786542
+ in azione...
Fine Simulazione

0||==||0 Visita Inventario Trattori a Guida Autonoma 0||==||0
ID Telaio: 13456
Modello = Trux
Peso (kg) = 5000
Anno Immatricolazione = 2010

ID Telaio: 54321
Modello = ElTractor
Peso (kg) = 5500
Anno Immatricolazione = 2021

ID Telaio: 786542
Modello = FarmPacker
Peso (kg) = 6500
Anno Immatricolazione = 2021

ID Telaio: 773344
Modello = Irrigo
Peso (kg) = 6000
Anno Immatricolazione = 2015

Stampa file CSV
Trattore;13456;TruX;5000;2010;-1
Trattore;54321;ElTractor;5500;2021;-1
Imballatrice;786542;FarmPacker;6500;2021;12
Irrigatore;773344;Irrigo;6000;2015;8
```