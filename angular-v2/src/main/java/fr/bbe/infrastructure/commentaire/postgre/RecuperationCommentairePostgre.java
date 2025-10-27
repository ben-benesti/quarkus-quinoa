package fr.bbe.infrastructure.commentaire.postgre;

import fr.bbe.domaine.modeles.Commentaire;
import fr.bbe.domaine.ports.sortie.IRecuperationCommentaire;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.List;

@ApplicationScoped
public class RecuperationCommentairePostgre implements IRecuperationCommentaire {

    @Inject
    CommentaireRepository commentaireRepository;

    @Override
    public List<Commentaire> recupererCommentairesPourUnLivre(Integer identifiantLivre) {
        List<CommentaireEntity> commentaireEntities = commentaireRepository.findByLivreId(identifiantLivre);
        return commentaireEntities.stream().map(CommentaireMapper::versCommentaire).toList();
    }
}
