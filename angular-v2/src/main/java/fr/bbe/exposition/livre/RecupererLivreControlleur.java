package fr.bbe.exposition.livre;

import fr.bbe.domaine.modeles.exception.LivreIntrouvableException;
import fr.bbe.domaine.ports.entree.IRecuperationLivreCU;
import fr.bbe.exposition.ConstructeurReponseRest;
import jakarta.inject.Inject;
import jakarta.ws.rs.core.Response;

public class RecupererLivreControlleur implements IRecupererLivreControlleur {
    @Inject
    IRecuperationLivreCU recuperationLivresCU;

    @Override
    public Response recupererCollectionLivres() {
        return ConstructeurReponseRest
                .creerReponseOK(recuperationLivresCU.recupererCollectionLivres());
    }

    @Override
    public Response recupererLivreParIdentifiant(Integer identifiantLivre) {
        try {
            return ConstructeurReponseRest
                    .creerReponseOK(recuperationLivresCU.recupererLivreParIdentifiant(identifiantLivre));
        } catch (LivreIntrouvableException exception) {
            return ConstructeurReponseRest.creerReponseNotFound(exception.getMessage());
        }

    }
}
