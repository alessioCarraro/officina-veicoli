package Alessio.persistence.web;

import Alessio.persistence.entity.Veicolo;
import Alessio.persistence.service.VeicoloService;
import io.quarkus.qute.Location;
import io.quarkus.qute.Template;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.Collections;
import java.util.List;

@Path("/storico")
public class StoricoPage {

    @Inject
    @Location("storico.qute.html")
    Template template;

    @Inject
    VeicoloService veicoloService;

    @GET
    @Produces(MediaType.TEXT_HTML)
    public Response cercaStorico(@QueryParam("targa") String targa) {
        List<Veicolo> storico = Collections.emptyList();

        if (targa != null && !targa.isBlank()) {
            storico = veicoloService.storicoVeicolo(targa.trim());
        }

        return Response.ok(
                template.data("storico", storico)
                        .data("targaCercata", targa)
        ).build();
    }
}