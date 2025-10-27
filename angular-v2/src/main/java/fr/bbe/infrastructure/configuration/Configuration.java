package fr.bbe.infrastructure.configuration;

import fr.bbe.domaine.casutilisations.RecuperationCommentaireCU;
import fr.bbe.domaine.casutilisations.RecuperationLivreCU;
import fr.bbe.infrastructure.commentaire.postgre.RecuperationCommentairePostgre;
import fr.bbe.infrastructure.livre.postgre.RecuperationLivrePostgre;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.Produces;

@ApplicationScoped
public class Configuration {

    @Inject
    RecuperationLivrePostgre recuperationLivresPostgre;

    @Inject
    RecuperationCommentairePostgre recuperationCommentairePostgre;

    @ApplicationScoped
    @Produces
    RecuperationLivreCU getRecuperationLivreCU() {
        return new RecuperationLivreCU(recuperationLivresPostgre);
    }

    @ApplicationScoped
    @Produces
    RecuperationCommentaireCU getRecuperationCommentaireCU() {
        return new RecuperationCommentaireCU(recuperationCommentairePostgre);
    }
}
