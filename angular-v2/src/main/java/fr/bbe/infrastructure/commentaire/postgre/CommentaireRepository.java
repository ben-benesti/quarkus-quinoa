package fr.bbe.infrastructure.commentaire.postgre;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;

@ApplicationScoped
public class CommentaireRepository implements PanacheRepository<CommentaireEntity> {
    public List<CommentaireEntity> findByLivreId(Integer identifiantLivre) {
        return list("identifiantLivre", identifiantLivre);
    }
}
