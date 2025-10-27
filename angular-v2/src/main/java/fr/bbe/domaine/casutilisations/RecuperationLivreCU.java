package fr.bbe.domaine.casutilisations;

import fr.bbe.domaine.modeles.Livre;
import fr.bbe.domaine.modeles.exception.LivreIntrouvableException;
import fr.bbe.domaine.ports.entree.IRecuperationLivreCU;
import fr.bbe.domaine.ports.sortie.IRecuperationLivre;

import java.util.List;

public class RecuperationLivreCU implements IRecuperationLivreCU {

    IRecuperationLivre recuperationLivres;

    public RecuperationLivreCU(IRecuperationLivre recuperationLivres) {
        this.recuperationLivres = recuperationLivres;
    }

    @Override
    public List<Livre> recupererCollectionLivres() {
        return recuperationLivres.recupererCollectionLivres();
    }

    @Override
    public Livre recupererLivreParIdentifiant(Integer identifiantLivre) throws LivreIntrouvableException {
        return recuperationLivres.recupererLivreParId(identifiantLivre);
    }
}
