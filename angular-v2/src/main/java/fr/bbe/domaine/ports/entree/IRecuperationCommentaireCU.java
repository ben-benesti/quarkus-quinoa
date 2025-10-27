package fr.bbe.domaine.ports.entree;

import fr.bbe.domaine.modeles.Commentaire;

import java.util.List;

public interface IRecuperationCommentaireCU {

    List<Commentaire> recupererCommentairesPourUnLivre(Integer identifiantLivre);
}
