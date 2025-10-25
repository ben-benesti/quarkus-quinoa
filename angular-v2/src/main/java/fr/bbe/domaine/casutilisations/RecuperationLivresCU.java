package fr.bbe.domaine.casutilisations;

import fr.bbe.domaine.modeles.Livre;
import fr.bbe.domaine.modeles.exception.LivreIntrouvableException;
import fr.bbe.domaine.ports.entree.IRecuperationLivresCU;
import fr.bbe.domaine.ports.sortie.IRecuperationLivres;

import java.util.List;

public class RecuperationLivresCU implements IRecuperationLivresCU {

    IRecuperationLivres recuperationLivres;

    public RecuperationLivresCU(IRecuperationLivres recuperationLivres) {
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
