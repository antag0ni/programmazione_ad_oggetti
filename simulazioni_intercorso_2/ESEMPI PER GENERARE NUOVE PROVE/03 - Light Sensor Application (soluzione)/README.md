Si chiede di completare il seguente codice per la realizzazione di una semplice applicazione per la gestione di misurazioni acquisite da un sensore di luminosità.

La classe LightSensorMeasure modella una misurazione effettuata da un sensore di luminosità ed è caratterizzata dagli attributi time (istante di rilevazione), value (valore misurato in lux) e sensorId del sensore che ha fornito la misurazione. Si scelga un tipo di dato opportuno per gli attributi, tenendo conto del codice parzialmente implementato (anche nella classe TestMain o nelle altre classi). Per le misurazioni è definito un ordine naturale che si basa su id del sensore e, a parità di id, sull'istante di rilevazione (ordine cronologico).

La classe LightSensorReport rappresenta il report delle misurazioni acquisite ed incapsula l'attributo report una collezione di LightSensorMeasure . La collezione ordina implicitamente le misurazioni inserite, in accordo all'ordine naturale previsto per le stesse.

Il report delle misurazioni dovrà essere esportato su file binario NON serializzato realizzando il metodo exportReport.
Inoltre, il metodo importReport dovrà consentire di importare il report a partire dal file di esportazione.

L'output del main fornito dovrà essere coerente il seguente

--- Visita Report: Sensori di luminosità ---
Time: 2023-04-01T06:43, Value (lux): 33.19509986971166, Sensor ID: 1
Time: 2023-06-25T03:02, Value (lux): 65.34019489838568, Sensor ID: 1
Time: 2023-09-18T22:31, Value (lux): 57.418361438136245, Sensor ID: 1
Time: 2023-10-02T18:07, Value (lux): 3.1436772497991927, Sensor ID: 1
Time: 2023-10-18T14:53, Value (lux): 21.019782895319437, Sensor ID: 2
Time: 2023-09-03T01:48, Value (lux): 72.2329895288915, Sensor ID: 3
--- Import Back-up ---
Time: 2023-04-01T06:43, Value (lux): 33.19509986971166, Sensor ID: 1
Time: 2023-06-25T03:02, Value (lux): 65.34019489838568, Sensor ID: 1
Time: 2023-09-18T22:31, Value (lux): 57.418361438136245, Sensor ID: 1
Time: 2023-10-02T18:07, Value (lux): 3.1436772497991927, Sensor ID: 1
Time: 2023-10-18T14:53, Value (lux): 21.019782895319437, Sensor ID: 2
Time: 2023-09-03T01:48, Value (lux): 72.2329895288915, Sensor ID: 3

Completare le zone contrassegnate con il codice necessario. 

N.B. Non tutte le parti contrassegnate con i simboli "??" richiedono intervento.

Per accedere direttamente alla pagina della documentazione di Java 8 usare il seguente URL:

https://docs.oracle.com/javase/8/docs/api/index.html