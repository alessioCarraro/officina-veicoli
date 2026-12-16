package Alessio.persistence.web;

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
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.net.URI;

@Path("/nuovo")
public class NuovoVeicoloPage {

    @Inject
    @Location("nuovoVeicolo.qute.html")
    Template template;

    @Inject
    VeicoloService veicoloService;

    @GET
    @Produces(MediaType.TEXT_HTML)
    public Response mostraForm() {
        return Response.ok(template.instance()).build();
    }

    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    public Response registraVeicolo(
            @FormParam("targa") String targa,
            @FormParam("modello") String modello,
            @FormParam("nomeProprietario") String nomeProprietario,
            @FormParam("cognomeProprietario") String cognomeProprietario,
            @FormParam("telefonoProprietario") String telefonoProprietario) {

        Veicolo v = new Veicolo();
        v.setTarga(targa);
        v.setModello(modello);
        v.setNomeProprietario(nomeProprietario);
        v.setCognomeProprietario(cognomeProprietario);
        v.setTelefonoProprietario(telefonoProprietario);

        veicoloService.riceviVeicolo(v);
        return Response.seeOther(URI.create("/")).build();
    }
}