package fr.bbe.exposition;

import fr.bbe.domaine.modeles.Livre;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.List;

public class TestLivresConstantes {

    public static final String API_LIVRES = "/livres";

    private static final DateTimeFormatter format = DateTimeFormatter.ofPattern("dd/MM/yyy");

    public static final Livre LIVRE_A = new Livre(
            1,
            "titre_a",
            "auteur_a",
            "desc_a",
            LocalDate.parse("01/01/2025", format),
            3.5F,
            List.of()
    );

    public static final Livre LIVRE_B = new Livre(
            2,
            "titre_b",
            "auteur_b",
            "desc_b",
            LocalDate.parse("02/01/2025", format),
            7.8F,
            List.of()
    );

}
