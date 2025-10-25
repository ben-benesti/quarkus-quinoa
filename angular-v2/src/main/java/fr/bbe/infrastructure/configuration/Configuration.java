package fr.bbe.infrastructure.configuration;

import fr.bbe.domaine.casutilisations.RecuperationLivresCU;
import fr.bbe.infrastructure.livres.csv.RecuperationLivresCsv;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.Produces;

@ApplicationScoped
public class Configuration {

    @Produces
    @ApplicationScoped
    RecuperationLivresCU getRecuperationLivreCU() {
        return new RecuperationLivresCU(
                new RecuperationLivresCsv()
        );
    }
}
