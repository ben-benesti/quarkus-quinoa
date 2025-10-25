package fr.bbe.infrastructure.livres;

import fr.bbe.domaine.modeles.Livre;
import fr.bbe.domaine.ports.sortie.IRecuperationLivres;

import java.util.List;

public class RecuperationLivresPostgre implements IRecuperationLivres {
    @Override
    public List<Livre> recupererCollectionLivres() {
        return List.of();
    }

    @Override
    public Livre recupererLivreParId(Integer identifiantLivre) {
        return null;
    }
}
