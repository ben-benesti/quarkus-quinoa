package fr.bbe.domaine.casutilisations.livre;

import fr.bbe.domaine.casutilisations.RecuperationLivreCU;
import fr.bbe.domaine.modeles.exception.LivreIntrouvableException;
import fr.bbe.domaine.ports.sortie.IRecuperationLivre;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

class RecuperationLivreCUTest {

    IRecuperationLivre recuperationLivres = Mockito.mock(IRecuperationLivre.class);

    @Nested
    @DisplayName("Récuperation d'un livre par son identifiant")
    class RecuperationLivreParIdentifiant {

        @Nested
        @DisplayName("Une exception est levée")
        class Exception {

            @Test
            @DisplayName("de type LivreIntrouvableException lorsque l'identifiant ne correspond à auncun livre")
            void recupererLivreParIdentifiant() throws LivreIntrouvableException {
                Mockito.when(recuperationLivres.recupererLivreParId(3)).thenThrow(
                        new LivreIntrouvableException("")
                );

                RecuperationLivreCU recuperationLivreCU = new RecuperationLivreCU(recuperationLivres);
                Assertions.assertThrows(LivreIntrouvableException.class,
                        () -> recuperationLivreCU.recupererLivreParIdentifiant(3));
            }

        }

    }
}