package fr.bbe.exposition.commentaire;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/commentaires")
public interface IRecupererCommentaireControlleur {

    @GET
    @Path("/{identifiantLivre}")
    @Produces(MediaType.APPLICATION_JSON)
    Response recupererCommentairesPourUnLivre(@PathParam("identifiantLivre") Integer identifiantLivre);

}
