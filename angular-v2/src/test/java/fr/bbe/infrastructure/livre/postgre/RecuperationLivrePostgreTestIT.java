package fr.bbe.infrastructure.livre.postgre;

import fr.bbe.domaine.modeles.Livre;
import fr.bbe.domaine.modeles.exception.LivreIntrouvableException;
import io.quarkus.test.junit.QuarkusTest;
import jakarta.inject.Inject;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

@QuarkusTest
class RecuperationLivrePostgreTestIT {

    @Inject
    RecuperationLivrePostgre recuperationLivrePostgre;

    @Test
    void recupererCollectionLivres() {
        List<Livre> livres = recuperationLivrePostgre.recupererCollectionLivres();

        Assertions.assertEquals(10, livres.size());
    }

    @Test
    void recupererLivreParId() throws LivreIntrouvableException {
        Livre livre = recuperationLivrePostgre.recupererLivreParId(101);
        Assertions.assertEquals(livre.getAuteur(), "A. Dumas");
    }

    @Test
    void recupererLivreParIdIntrouvable() {
        Assertions.assertThrows(LivreIntrouvableException.class,
                (() ->  recuperationLivrePostgre.recupererLivreParId(0)));
    }
}