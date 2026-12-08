package Alessio.persistence.repository;

import Alessio.persistence.entity.StatoLavorazione;
import Alessio.persistence.entity.Veicolo;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import java.time.LocalDate;
import java.util.List;

@ApplicationScoped
public class VeicoloRepository implements PanacheRepository<Veicolo> {

    public List<Veicolo> trovaPresenti() {
        return list("stato != ?1", StatoLavorazione.RITIRATO);
    }

    public List<Veicolo> trovaStoricoVeicolo(String targa) {
        return list("UPPER(targa) = ?1 ORDER BY dataIngresso DESC", targa.trim().toUpperCase());
    }

    public boolean haIngressoAperto(String targa) {
        return count("UPPER(targa) = ?1 AND stato != ?2", targa.trim().toUpperCase(), StatoLavorazione.RITIRATO) > 0;
    }

    public List<Veicolo> trovaPresentiNelGiorno(LocalDate giorno) {
        return list("dataIngresso <= ?1 AND (dataRitiro IS NULL OR dataRitiro >= ?1)", giorno);
    }
}