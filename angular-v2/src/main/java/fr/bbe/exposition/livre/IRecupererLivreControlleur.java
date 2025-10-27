package fr.bbe.exposition.livre;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/livres")
public interface IRecupererLivreControlleur {

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    Response recupererCollectionLivres();

    @GET
    @Path("/{identifiantLivre}")
    @Produces(MediaType.APPLICATION_JSON)
    Response recupererLivreParIdentifiant(@PathParam("identifiantLivre") Integer identifiantLivre);

}
