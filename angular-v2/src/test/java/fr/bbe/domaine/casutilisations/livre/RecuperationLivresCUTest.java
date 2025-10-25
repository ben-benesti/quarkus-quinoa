package fr.bbe.domaine.casutilisations.livre;

import fr.bbe.domaine.casutilisations.RecuperationLivresCU;
import fr.bbe.domaine.modeles.exception.LivreIntrouvableException;
import fr.bbe.domaine.ports.sortie.IRecuperationLivres;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

class RecuperationLivresCUTest {

    IRecuperationLivres recuperationLivres = Mockito.mock(IRecuperationLivres.class);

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

                RecuperationLivresCU recuperationLivresCU = new RecuperationLivresCU(recuperationLivres);
                Assertions.assertThrows(LivreIntrouvableException.class,
                        () -> recuperationLivresCU.recupererLivreParIdentifiant(3));
            }

        }

    }
}