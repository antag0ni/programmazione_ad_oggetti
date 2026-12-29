Estensione: Sincronizzazione e backup automatico su thread dedicato (versione thread-safe)

A partire dall'applicazione sviluppata per la gestione di misurazioni acquisite da un sensore di luminosità, realizzare una versione thread-safe per effettuare un backup automatico mediante un thread dedicato.

    Sincronizzazione di LightSensorReport: Rendere thread-safe l'accesso alla collezione interna (measCollection) tramite metodi dichiarati usando il modificatore synchronized per prevenire ConcurrentModificationException in caso di accessi concorrenti.

    Classe BackupAutomatico: Implementare l'interfaccia Runnable prevedendo un costruttore che accetti il riferimento a LightSensorReport, il percorso del file binario e l'intervallo di salvataggio in millisecondi. 
    
    Nel metodo run():
        verificare l'eventuale esistenza di un file di backup precedente e caricarlo tramite importReport;
        eseguire periodicamente (Thread.sleep) il salvataggio su file tramite exportReport e la successiva rilettura di verifica tramite importReport;
        gestire l'interruzione (InterruptedException e verifica di isInterrupted()) per consentire una terminazione pulita senza ricorrere a join() né a thread daemon.
        
    Aggiornamento di TestMain: Istanziare e avviare il thread associato a BackupAutomatico in parallelo al popolamento e all'inserimento progressivo di nuove misurazioni nel report, arrestando il thread secondario al termine dell'esecuzione tramite interrupt().
