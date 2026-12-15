package Alessio.persistence.service;

import Alessio.persistence.entity.StatoLavorazione;
import Alessio.persistence.entity.Veicolo;
import Alessio.persistence.repository.VeicoloRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.BadRequestException;
import jakarta.ws.rs.NotFoundException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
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

    @Transactional
    public Veicolo cambiaStato(Long id, StatoLavorazione nuovoStato) {
        Veicolo veicolo = veicoloRepository.findById(id);
        if (veicolo == null) {
            throw new NotFoundException("Veicolo non trovato");
        }

        StatoLavorazione statoAttuale = veicolo.getStato();
        if (!transizioneValida(statoAttuale, nuovoStato)) {
            throw new BadRequestException("Passaggio di stato non consentito da " + statoAttuale + " a " + nuovoStato);
        }

        veicolo.setStato(nuovoStato);
        LocalDate oggi = LocalDate.now();

        if (nuovoStato == StatoLavorazione.IN_LAVORAZIONE) {
            veicolo.setDataInizioLavorazione(oggi);
        } else if (nuovoStato == StatoLavorazione.PRONTO) {
            if (veicolo.getDataInizioLavorazione() == null) {
                veicolo.setDataInizioLavorazione(oggi);
            }
            veicolo.setDataFineLavorazione(oggi);
        } else if (nuovoStato == StatoLavorazione.RITIRATO) {
            if (veicolo.getDataFineLavorazione() == null) {
                veicolo.setDataFineLavorazione(oggi);
            }
            veicolo.setDataRitiro(oggi);
        }

        return veicolo;
    }

    private boolean transizioneValida(StatoLavorazione attuale, StatoLavorazione prossimo) {
        if (attuale == null || prossimo == null || attuale == prossimo) {
            return false;
        }
        if (attuale == StatoLavorazione.ARRIVATO && prossimo == StatoLavorazione.ACCETTATO) {
            return true;
        }
        if (attuale == StatoLavorazione.ACCETTATO && prossimo == StatoLavorazione.IN_LAVORAZIONE) {
            return true;
        }
        if (attuale == StatoLavorazione.IN_LAVORAZIONE && prossimo == StatoLavorazione.PRONTO) {
            return true;
        }
        if (attuale == StatoLavorazione.PRONTO && prossimo == StatoLavorazione.RITIRATO) {
            return true;
        }
        return false;
    }

    public byte[] esportaExcel(List<Veicolo> veicoli) throws IOException {
        try (Workbook wb = new XSSFWorkbook();
             ByteArrayOutputStream out = new ByteArrayOutputStream()) {

            Sheet sheet = wb.createSheet("Veicoli");

            Row header = sheet.createRow(0);
            String[] titoli = {"ID", "Targa", "Modello", "Nome", "Cognome", "Telefono", "Stato", "Ingresso", "Inizio", "Fine", "Ritiro"};
            for (int i = 0; i < titoli.length; i++) {
                header.createCell(i).setCellValue(titoli[i]);
            }

            int r = 1;
            for (Veicolo v : veicoli) {
                Row row = sheet.createRow(r++);
                row.createCell(0).setCellValue(v.getId());
                row.createCell(1).setCellValue(v.getTarga());
                row.createCell(2).setCellValue(v.getModello());
                row.createCell(3).setCellValue(v.getNomeProprietario());
                row.createCell(4).setCellValue(v.getCognomeProprietario());
                row.createCell(5).setCellValue(v.getTelefonoProprietario());
                row.createCell(6).setCellValue(String.valueOf(v.getStato()));
                row.createCell(7).setCellValue(String.valueOf(v.getDataIngresso()));
                row.createCell(8).setCellValue(String.valueOf(v.getDataInizioLavorazione()));
                row.createCell(9).setCellValue(String.valueOf(v.getDataFineLavorazione()));
                row.createCell(10).setCellValue(String.valueOf(v.getDataRitiro()));
            }

            wb.write(out);
            return out.toByteArray();
        }
    }

}