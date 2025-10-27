package fr.bbe.infrastructure.livre.postgre;

import fr.bbe.domaine.modeles.Livre;
import fr.bbe.domaine.modeles.exception.LivreIntrouvableException;
import fr.bbe.domaine.ports.sortie.IRecuperationLivre;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.List;

@ApplicationScoped
public class RecuperationLivrePostgre implements IRecuperationLivre {

    @Inject
    LivreRepository livreRepository;

    @Override
    public List<Livre> recupererCollectionLivres() {
        List<LivreEntity> livreEntities =  livreRepository.listAll();
        return livreEntities.stream().map(LivreMapper::versLivre).toList();
    }

    @Override
    public Livre recupererLivreParId(Integer identifiantLivre) throws LivreIntrouvableException {
        LivreEntity livreEntity = livreRepository.findById(identifiantLivre.longValue());
        if (livreEntity == null) {
            throw new LivreIntrouvableException("le livre " + identifiantLivre + " est introuvable");
        }
        return LivreMapper.versLivre(livreEntity);
    }
}
