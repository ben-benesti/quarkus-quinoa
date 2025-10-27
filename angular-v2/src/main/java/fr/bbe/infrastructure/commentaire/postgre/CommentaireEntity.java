package fr.bbe.infrastructure.commentaire.postgre;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.time.LocalDate;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Accessors(chain = true)
@Table(name = "commentaires")
public class CommentaireEntity {
    @Id
    private Integer identifiant;
    private Integer identifiantLivre;
    private String auteur;
    private String contenu;
    private LocalDate dateCreation;
}
