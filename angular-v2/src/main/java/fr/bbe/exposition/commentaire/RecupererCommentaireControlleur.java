package fr.bbe.exposition.commentaire;

import fr.bbe.domaine.ports.entree.IRecuperationCommentaireCU;
import fr.bbe.exposition.ConstructeurReponseRest;
import jakarta.inject.Inject;
import jakarta.ws.rs.core.Response;

public class RecupererCommentaireControlleur implements IRecupererCommentaireControlleur {
    @Inject
    IRecuperationCommentaireCU recuperationCommentaireCU;

    @Override
    public Response recupererCommentairesPourUnLivre(Integer identifiantLivre) {
        return ConstructeurReponseRest.creerReponseOK(
                recuperationCommentaireCU.recupererCommentairesPourUnLivre(identifiantLivre)
        );
    }
}
