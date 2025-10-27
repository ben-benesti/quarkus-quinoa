package fr.bbe.infrastructure.commentaire.postgre;

import fr.bbe.domaine.modeles.Commentaire;

public class CommentaireMapper {

    public static CommentaireEntity versEntity(Commentaire commentaire) {
        return new CommentaireEntity()
                .setIdentifiant(commentaire.getIdentifiant())
                .setIdentifiantLivre(commentaire.getIdentifiantLivre())
                .setContenu(commentaire.getContenu())
                .setDateCreation(commentaire.getDateCreation())
                .setAuteur(commentaire.getAuteur());
    }

    public static Commentaire versCommentaire(CommentaireEntity commentaireEntity) {
        return new Commentaire()
                .setIdentifiant(commentaireEntity.getIdentifiant())
                .setIdentifiantLivre(commentaireEntity.getIdentifiantLivre())
                .setContenu(commentaireEntity.getContenu())
                .setDateCreation(commentaireEntity.getDateCreation())
                .setAuteur(commentaireEntity.getAuteur());
    }
}
