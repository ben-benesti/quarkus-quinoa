package fr.bbe.exposition;

import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.Response.Status;

import java.io.Serializable;

public class ConstructeurReponseRest implements Serializable {

    private ConstructeurReponseRest() {
        //not called
    }

    public static Response creerReponseOK(final Object objetRetourRessource) {
        return creerResponse(objetRetourRessource, Status.OK.getStatusCode());
    }

    public static Response creerReponseBadRequest(final Object objetRetourRessource) {
        return creerResponse(objetRetourRessource, Status.BAD_REQUEST.getStatusCode());
    }

    public static Response creerReponseKO(final Object objetRetourRessource) {
        return creerResponse(objetRetourRessource, Status.INTERNAL_SERVER_ERROR.getStatusCode());
    }

    public static Response creerReponseNotFound(final Object objetRetourRessource) {
        return creerResponse(objetRetourRessource, Status.NOT_FOUND.getStatusCode());
    }


    public static Response creerResponse(final Object objetRetourRessource, final int statusCode) {
        return Response.status(statusCode)
                .entity(objetRetourRessource)
                .type(MediaType.APPLICATION_JSON)
                .build();
    }
}