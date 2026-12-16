package Alessio.persistence.web;

import Alessio.persistence.entity.StatoLavorazione;
import Alessio.persistence.entity.Veicolo;
import Alessio.persistence.service.VeicoloService;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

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

    @POST
    public Response registraIngresso(@Valid Veicolo veicolo) {
        Veicolo salvato = veicoloService.riceviVeicolo(veicolo);
        return Response.status(Response.Status.CREATED).entity(salvato).build();
    }

    @PATCH
    @Path("/{id}/stato")
    public Veicolo aggiornaStato(@PathParam("id") Long id, @QueryParam("nuovoStato") StatoLavorazione nuovoStato) {
        if (nuovoStato == null) {
            throw new BadRequestException("Parametro 'nuovoStato' obbligatorio");
        }
        return veicoloService.cambiaStato(id, nuovoStato);
    }

    @GET
    @Path("/export")
    @Produces(MediaType.APPLICATION_OCTET_STREAM)
    public Response exportExcel(@QueryParam("data") String data) throws java.io.IOException {
        List<Veicolo> lista;
        String nomeFile;

        if (data != null && !data.isBlank()) {
            try {
                lista = veicoloService.presentiNelGiorno(LocalDate.parse(data));
                nomeFile = "veicoli_" + data + ".xlsx";
            } catch (DateTimeParseException e) {
                throw new BadRequestException("Formato data non valido, usa YYYY-MM-DD");
            }
        } else {
            lista = veicoloService.listaPresenti();
            nomeFile = "veicoli_officina.xlsx";
        }

        byte[] excel = veicoloService.esportaExcel(lista);
        return Response.ok(excel)
                .header("Content-Disposition", "attachment; filename=\"" + nomeFile + "\"")
                .build();
    }
}