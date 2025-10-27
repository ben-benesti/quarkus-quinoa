package fr.bbe.exposition.livre;

import fr.bbe.domaine.modeles.Livre;
import fr.bbe.domaine.modeles.exception.LivreIntrouvableException;
import fr.bbe.domaine.ports.entree.IRecuperationLivreCU;
import io.quarkus.test.InjectMock;
import io.quarkus.test.junit.QuarkusTest;
import org.apache.http.HttpStatus;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.ArrayList;
import java.util.List;

import static fr.bbe.exposition.TestLivresConstantes.*;
import static io.restassured.RestAssured.given;

@QuarkusTest
public class LivreControllerRestTest {

    @InjectMock
    IRecuperationLivreCU recuperationLivresCU;

    @Nested
    @DisplayName("Lorsque je récupère la collection de tous les livres existants")
    class RecupererCollectionLivres {

        @Nested
        @DisplayName("la liste des livres s'affiche")
        class CasNominal {

            @Test
            @DisplayName("quand je fais un appel pour récupérer la collection")
            public void recuperationLivres() {
                Mockito.when(recuperationLivresCU.recupererCollectionLivres())
                        .thenReturn(List.of(LIVRE_A,LIVRE_B));

                List<Livre> expected = new ArrayList<>();
                expected.add(LIVRE_A);
                expected.add(LIVRE_B);

                given()
                        .header("Accept","application/json")
                        .when()
                        .get(API_LIVRES)
                        .then()
                        .statusCode(HttpStatus.SC_OK)
                        .body(Matchers.equalTo("[{\"identifiant\":1,\"titre\":\"titre_a\",\"auteur\":\"auteur_a\",\"description\":\"desc_a\",\"dateSortie\":\"2025-01-01\",\"note\":3.5},{\"identifiant\":2,\"titre\":\"titre_b\",\"auteur\":\"auteur_b\",\"description\":\"desc_b\",\"dateSortie\":\"2025-01-02\",\"note\":7.8}]"));
            }
        }
    }

    @Nested
    @DisplayName("Lorsque je récupère un livre par son identifiant")
    class RecupererLivreParId {

        @Nested
        @DisplayName("Une exception est levée")
        class Exception {

            @Test
            @DisplayName("et renvoie une erreur 404 si l'identifiant requis ne correspond à aucun Livre")
            public void identifiantLivreIntrouvable() throws LivreIntrouvableException {
                String message = "Le livre avec l'identifiant 3 est introuvable";
                Mockito.when(recuperationLivresCU.recupererLivreParIdentifiant(3))
                        .thenThrow(new LivreIntrouvableException(message));

                given()
                        .header("Accept","application/json")
                        .when()
                        .get(API_LIVRES+"/3")
                        .then()
                        .statusCode(HttpStatus.SC_NOT_FOUND)
                        .body(Matchers.equalTo(message));
            }
        }

        @Nested
        @DisplayName("le livre s'affiche")
        class CasNominal {

            @Test
            @DisplayName("quand je fais un appel par id")
            public void recuperationLivres() throws LivreIntrouvableException {
                Mockito.when(recuperationLivresCU.recupererLivreParIdentifiant(1))
                        .thenReturn(LIVRE_A);

                given()
                        .header("Accept","application/json")
                        .when()
                        .get(API_LIVRES+"/1")
                        .then()
                        .statusCode(HttpStatus.SC_OK)
                        .body(Matchers.equalTo("{\"identifiant\":1,\"titre\":\"titre_a\",\"auteur\":\"auteur_a\",\"description\":\"desc_a\",\"dateSortie\":\"2025-01-01\",\"note\":3.5}"));
            }
        }
    }
}
