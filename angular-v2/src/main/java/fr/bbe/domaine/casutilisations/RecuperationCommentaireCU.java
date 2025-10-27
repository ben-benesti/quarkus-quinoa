package fr.bbe.domaine.casutilisations;

import fr.bbe.domaine.modeles.Commentaire;
import fr.bbe.domaine.ports.entree.IRecuperationCommentaireCU;
import fr.bbe.domaine.ports.sortie.IRecuperationCommentaire;

import java.util.List;

public class RecuperationCommentaireCU implements IRecuperationCommentaireCU {

    IRecuperationCommentaire recuperationCommentaire;

    public RecuperationCommentaireCU(IRecuperationCommentaire recuperationCommentaire) {
        this.recuperationCommentaire = recuperationCommentaire;
    }

    @Override
    public List<Commentaire> recupererCommentairesPourUnLivre(Integer identifiantLivre) {
        return recuperationCommentaire.recupererCommentairesPourUnLivre(identifiantLivre);
    }
}
