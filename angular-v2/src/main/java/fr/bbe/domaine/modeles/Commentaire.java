package fr.bbe.domaine.modeles;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.experimental.Accessors;

@Data
@AllArgsConstructor
@Accessors(chain = true)
public class Commentaire {
    private String auteur;
    private String contenu;
}
