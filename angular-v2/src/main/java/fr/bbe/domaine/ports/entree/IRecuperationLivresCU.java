package fr.bbe.domaine.ports.entree;

import fr.bbe.domaine.modeles.Livre;
import fr.bbe.domaine.modeles.exception.LivreIntrouvableException;

import java.util.List;

public interface IRecuperationLivresCU {

    List<Livre> recupererCollectionLivres();

    Livre recupererLivreParIdentifiant(Integer identifiantLivre) throws LivreIntrouvableException;
}
