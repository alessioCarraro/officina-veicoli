**OFFICINA VEICOLI**

Applicazione web sviluppata con Quarkus per gestire gli ingressi, lo stato di lavorazione e lo storico dei veicoli in un'officina meccanica.

**Funzionalità principali**
- Registrazione ingresso di nuovo veicolo (prevede inserimento di targa, modello e dati proprietario)
- Visualizzazione dei veicoli attualmente presenti in officina filtrabili per data
- Aggiornamento dello stato di lavorazione con registrazione e aggiornamento delle date (`IN_ATTESA`, `ACCETTATO`, `IN_LAVORAZIONE`, `PRONTO`, `RITIRATO`)
- Ricerca dello storico completo degli ingressi per targa
- Esportazione in file excel dei veicoli presenti 

**Tecnologie utilizzate**

- Java / Quarkus
- PostgreSQL + Hibernate ORM con Panache
- Qute
- Apache POI

**Avvio del progetto**

1. Assicurarsi di avere PostgreSQL attivo in locale con il database configurato in `src/main/resources/application.properties`.
2. Avviare l'applicazione dal terminale nella cartella principale del progetto:
```bash
./mvnw quarkus:dev