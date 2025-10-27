package fr.bbe.infrastructure.commentaire.postgre;

import fr.bbe.domaine.modeles.Commentaire;
import io.quarkus.test.junit.QuarkusTest;
import jakarta.inject.Inject;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

@QuarkusTest
class RecuperationCommentairePostgreTestIT {

    @Inject
    RecuperationCommentairePostgre recuperationCommentairePostgre;

    @Test
    void recuperationCommentaires() {
        List<Commentaire> commentaires = recuperationCommentairePostgre.recupererCommentairesPourUnLivre(101);
        Assertions.assertEquals(2,commentaires.size());
    }

    @Test
    void recuperationCommentairesLivreInexistant() {
        List<Commentaire> commentaires = recuperationCommentairePostgre.recupererCommentairesPourUnLivre(0);
        Assertions.assertTrue(commentaires.isEmpty());
    }

}