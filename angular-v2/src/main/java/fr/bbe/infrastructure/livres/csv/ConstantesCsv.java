package fr.bbe.infrastructure.livres.csv;

import java.time.format.DateTimeFormatter;

public class ConstantesCsv {
    public static final String CHEMIN_FICHIER_CSV = "livres.csv";
    public static final String COLONNE_IDENTIFIANT = "identifiant";
    public static final String COLONNE_AUTEUR = "auteur";
    public static final String COLONNE_DESCRIPTION = "description";
    public static final String COLONNE_TITRE = "titre";
    public static final String COLONNE_DATE_SORTIE = "dateSortie";
    public static final String COLONNE_NOTE = "note";
    public static final String COLONNE_COMMENTAIRES = "commentaires";
    public static final DateTimeFormatter FORMAT_DATE = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    public static final String SEPARATEUR_COMMENTAIRE = "#";
    public static final String SEPARATEUR_AUTEUR_CONTENU = "!";
    public static final String MESSAGE_ERREUR_LIVRE_INTROUVABLE = "L'identifiant %s ne correspond à aucun livre";



}
