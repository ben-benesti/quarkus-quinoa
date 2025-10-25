package fr.bbe.domaine.ports.sortie;

import fr.bbe.domaine.modeles.Livre;
import fr.bbe.domaine.modeles.exception.LivreIntrouvableException;

import java.util.List;

public interface IRecuperationLivres {

    List<Livre> recupererCollectionLivres();

    Livre recupererLivreParId(Integer identifiantLivre) throws LivreIntrouvableException;
}
