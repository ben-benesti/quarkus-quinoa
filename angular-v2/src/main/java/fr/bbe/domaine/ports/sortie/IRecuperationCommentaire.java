package fr.bbe.domaine.ports.sortie;

import fr.bbe.domaine.modeles.Commentaire;

import java.util.List;

public interface IRecuperationCommentaire {

    List<Commentaire> recupererCommentairesPourUnLivre(Integer identifiantLivre);
}
