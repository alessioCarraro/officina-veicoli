package Alessio.persistence.service;

import Alessio.persistence.entity.Veicolo;
import Alessio.persistence.repository.VeicoloRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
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

}