package fr.bbe.domaine.modeles;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Accessors(chain = true)
public class Commentaire {
    private Integer identifiant;
    private Integer identifiantLivre;
    private String auteur;
    private String contenu;
    private LocalDate dateCreation;
}
