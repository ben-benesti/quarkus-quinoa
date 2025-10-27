package fr.bbe.infrastructure.livre.postgre;

import fr.bbe.domaine.modeles.Livre;

public class LivreMapper {

    public static LivreEntity versEntity(Livre livre) {
        return new LivreEntity()
                .setIdentifiant(livre.getIdentifiant())
                .setDescription(livre.getDescription())
                .setTitre(livre.getTitre())
                .setNote(livre.getNote())
                .setDateSortie(livre.getDateSortie())
                .setAuteur(livre.getAuteur());
    }

    public static Livre versLivre(LivreEntity livreEntity) {
        return new Livre()
                .setIdentifiant(livreEntity.getIdentifiant())
                .setDescription(livreEntity.getDescription())
                .setTitre(livreEntity.getTitre())
                .setNote(livreEntity.getNote())
                .setDateSortie(livreEntity.getDateSortie())
                .setAuteur(livreEntity.getAuteur());
    }
}
