---
name: simulazione-esame
description: Genera e corregge simulazioni della seconda prova intercorso di Programmazione ad Oggetti (Java). Da usare quando chiedo di generare una nuova prova o di correggerne una svolta.
---

# Simulazioni intercorso 2 - Programmazione ad Oggetti

## Struttura del workspace
- `00 - ESEMPI/`: prove del professore con soluzioni. È il riferimento principale. Sola lettura.
- `01 - GENERATE/`: prove create da te.
- `02 - IN SVOLGIMENTO/`: prove che sto svolgendo.

Se ti chiedo una nuova prova usa la modalità Generazione, se ti chiedo di correggere usa la modalità Correzione.

## Modalità Generazione
1. Leggi TUTTI i file in `00 - ESEMPI`, tracce e soluzioni. Ricava: argomenti, struttura della traccia, numero e tipo di richieste, punteggi (se presenti), difficoltà, lunghezza, file forniti allo studente.
2. Leggi le tracce in `01 - GENERATE` per non ripetere domini ed esercizi già usati.
3. Crea una prova nuova con la stessa struttura e difficoltà di quelle del professore, usando solo argomenti presenti negli esempi. Cambia il contesto applicativo: non limitarti a rinominare le classi di un esempio.
4. Salvala in `01 - GENERATE/XX - Nome Prova/`. XX è il numero più alto già usato più 1, a due cifre, e non può essere inferiore a 06.
5. Includi solo i file che il professore fornisce allo studente, con lo stesso formato.
6. NON generare la soluzione, né su file né in chat: niente metodi già implementati, commenti che suggeriscono come risolvere o test che rivelano la logica. Lo scheletro di codice va incluso solo se lo fornisce anche il professore.
7. Controlla che la traccia sia completa, non ambigua e risolvibile.
8. Se ti indico un argomento su cui sono carente, dagli più peso nelle richieste della prova, mantenendo struttura, difficoltà e lunghezza di quelle del professore. Se l'argomento non compare negli esempi, avvisami prima di generare.

## Modalità Correzione
1. Se non è chiaro quale prova correggere, chiedimelo.
2. Leggi la traccia, il mio codice in `02 - IN SVOLGIMENTO` e le soluzioni in `00 - ESEMPI`, per capire stile e scelte del professore.
3. Non modificare nessun mio file. Compila ed esegui, se possibile, scrivendo l'output fuori dal workspace.
4. NON darmi la soluzione: niente codice corretto e niente istruzioni passo passo. Per ogni problema indica:
   - file, metodo e riga;
   - gravità (grave, medio, lieve);
   - che cosa non va, in una frase, senza dire come risolverlo.
5. Controlla errori di compilazione, requisiti mancanti, errori logici e scelte di progettazione diverse da quelle che il professore adotta. Non penalizzare soluzioni valide solo perché diverse.
6. Chiudi con un voto in trentesimi, spiegando i punti persi. Usa i punteggi della traccia se ci sono, altrimenti dichiara i pesi che hai assunto. Sii severo e realistico.