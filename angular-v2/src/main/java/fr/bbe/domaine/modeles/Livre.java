package fr.bbe.domaine.modeles;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.time.LocalDate;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Accessors(chain = true)
public class Livre {
    private Integer identifiant;
    private String titre;
    private String auteur;
    private String description;
    private LocalDate dateSortie;
    private Float note;
    private List<Commentaire> commentaires;
}
