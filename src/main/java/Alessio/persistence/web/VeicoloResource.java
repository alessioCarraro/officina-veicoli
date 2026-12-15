package Alessio.persistence.web;

import Alessio.persistence.entity.Veicolo;
import Alessio.persistence.service.VeicoloService;
import jakarta.inject.Inject;
import jakarta.ws.rs.BadRequestException;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

@Path("/veicoli")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class VeicoloResource {

    @Inject
    VeicoloService veicoloService;

    @GET
    @Path("/presenti")
    public List<Veicolo> getPresenti() {
        return veicoloService.listaPresenti();
    }

    @GET
    @Path("/storico/{targa}")
    public List<Veicolo> getStorico(@PathParam("targa") String targa) {
        return veicoloService.storicoVeicolo(targa);
    }

    @GET
    @Path("/giorno")
    public List<Veicolo> getPresentiNelGiorno(@QueryParam("data") String data) {
        if (data == null || data.isBlank()) {
            throw new BadRequestException("Parametro 'data' obbligatorio (formato YYYY-MM-DD)");
        }
        try {
            LocalDate giorno = LocalDate.parse(data);
            return veicoloService.presentiNelGiorno(giorno);
        } catch (DateTimeParseException e) {
            throw new BadRequestException("Formato data non valido, usa YYYY-MM-DD");
        }
    }
}