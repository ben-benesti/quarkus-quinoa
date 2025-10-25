package fr.bbe.exposition.livres;

import fr.bbe.domaine.modeles.exception.LivreIntrouvableException;
import fr.bbe.domaine.ports.entree.IRecuperationLivresCU;
import fr.bbe.exposition.ConstructeurReponseRest;
import jakarta.inject.Inject;
import jakarta.ws.rs.core.Response;

public class RecupererLivresControlleur implements IRecupererLivresControlleur{
    @Inject
    IRecuperationLivresCU recuperationLivresCU;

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
