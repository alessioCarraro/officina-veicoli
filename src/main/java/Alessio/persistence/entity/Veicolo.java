package Alessio.persistence.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDate;

@Entity
@Table(name = "veicoli")
public class Veicolo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Targa obbligatoria")
    private String targa;

    @NotBlank(message = "Modello obbligatorio")
    private String modello;

    @NotBlank(message = "Nome proprietario obbligatorio")
    private String nomeProprietario;

    @NotBlank(message = "Cognome proprietario obbligatorio")
    private String cognomeProprietario;

    private String telefonoProprietario;

    @Enumerated(EnumType.STRING)
    private StatoLavorazione stato;

    private LocalDate dataIngresso;
    private LocalDate dataInizioLavorazione;
    private LocalDate dataFineLavorazione;
    private LocalDate dataRitiro;

    public Veicolo() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTarga() {
        return targa;
    }

    public void setTarga(String targa) {
        this.targa = targa;
    }

    public String getModello() {
        return modello;
    }

    public void setModello(String modello) {
        this.modello = modello;
    }

    public String getNomeProprietario() {
        return nomeProprietario;
    }

    public void setNomeProprietario(String nomeProprietario) {
        this.nomeProprietario = nomeProprietario;
    }

    public String getCognomeProprietario() {
        return cognomeProprietario;
    }

    public void setCognomeProprietario(String cognomeProprietario) {
        this.cognomeProprietario = cognomeProprietario;
    }

    public String getTelefonoProprietario() {
        return telefonoProprietario;
    }

    public void setTelefonoProprietario(String telefonoProprietario) {
        this.telefonoProprietario = telefonoProprietario;
    }

    public StatoLavorazione getStato() {
        return stato;
    }

    public void setStato(StatoLavorazione stato) {
        this.stato = stato;
    }

    public LocalDate getDataIngresso() {
        return dataIngresso;
    }

    public void setDataIngresso(LocalDate dataIngresso) {
        this.dataIngresso = dataIngresso;
    }

    public LocalDate getDataInizioLavorazione() {
        return dataInizioLavorazione;
    }

    public void setDataInizioLavorazione(LocalDate dataInizioLavorazione) {
        this.dataInizioLavorazione = dataInizioLavorazione;
    }

    public LocalDate getDataFineLavorazione() {
        return dataFineLavorazione;
    }

    public void setDataFineLavorazione(LocalDate dataFineLavorazione) {
        this.dataFineLavorazione = dataFineLavorazione;
    }

    public LocalDate getDataRitiro() {
        return dataRitiro;
    }

    public void setDataRitiro(LocalDate dataRitiro) {
        this.dataRitiro = dataRitiro;
    }
}