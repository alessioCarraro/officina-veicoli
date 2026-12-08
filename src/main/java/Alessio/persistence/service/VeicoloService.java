package Alessio.persistence.service;

import Alessio.persistence.entity.StatoLavorazione;
import Alessio.persistence.entity.Veicolo;
import Alessio.persistence.repository.VeicoloRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.BadRequestException;

import java.time.LocalDate;
import java.util.List;

@ApplicationScoped
public class VeicoloService {

    @Inject
    VeicoloRepository veicoloRepository;

    public List<Veicolo> listaPresenti() {
        return veicoloRepository.trovaPresenti();
    }

    public List<Veicolo> storicoVeicolo(String targa) {
        return veicoloRepository.trovaStoricoVeicolo(targa);
    }

    public List<Veicolo> presentiNelGiorno(LocalDate giorno) {
        return veicoloRepository.trovaPresentiNelGiorno(giorno);
    }

    @Transactional
    public Veicolo riceviVeicolo(Veicolo veicolo) {
        if (veicolo.getTarga() == null || veicolo.getTarga().isBlank()) {
            throw new BadRequestException("La targa è obbligatoria");
        }
        String targa = veicolo.getTarga().trim().toUpperCase();
        if (veicoloRepository.haIngressoAperto(targa)) {
            throw new BadRequestException("Veicolo con targa '" + targa + "' già presente in officina");
        }

        veicolo.setTarga(targa);
        veicolo.setStato(StatoLavorazione.ARRIVATO);
        if (veicolo.getDataIngresso() == null) {
            veicolo.setDataIngresso(LocalDate.now());
        }
        veicolo.setDataInizioLavorazione(null);
        veicolo.setDataFineLavorazione(null);
        veicolo.setDataRitiro(null);

        veicoloRepository.persist(veicolo);
        return veicolo;
    }

}