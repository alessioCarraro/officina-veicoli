package Alessio.persistence.web;

import Alessio.persistence.entity.StatoLavorazione;
import Alessio.persistence.entity.Veicolo;
import Alessio.persistence.service.VeicoloService;
import io.quarkus.qute.Location;
import io.quarkus.qute.Template;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.FormParam;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.net.URI;
import java.time.LocalDate;
import java.util.List;

@Path("/")
public class Homepage {

    @Inject
    @Location("homepage.qute.html")
    Template template;

    @Inject
    VeicoloService veicoloService;

    @GET
    @Produces(MediaType.TEXT_HTML)
    public Response visualizzaHome(@QueryParam("data") String data) {
        List<Veicolo> veicoli;

        if (data != null && !data.isBlank()) {
            veicoli = veicoloService.presentiNelGiorno(LocalDate.parse(data));
        } else {
            veicoli = veicoloService.listaPresenti();
        }

        return Response.ok(
                template.data("veicoli", veicoli)
                        .data("dataSelezionata", data)
                        .data("stati", StatoLavorazione.values())
        ).build();
    }

    @POST
    @Path("/veicolo/{id}/stato")
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    public Response aggiornaStatoDaForm(@PathParam("id") Long id, @FormParam("nuovoStato") StatoLavorazione nuovoStato) {
        veicoloService.cambiaStato(id, nuovoStato);
        return Response.seeOther(URI.create("/")).build();
    }
}