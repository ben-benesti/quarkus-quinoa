package fr.bbe.infrastructure.livre.csv;

import fr.bbe.domaine.modeles.Livre;
import fr.bbe.domaine.modeles.exception.LivreIntrouvableException;
import fr.bbe.domaine.ports.sortie.IRecuperationLivre;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.text.ParseException;
import java.time.LocalDate;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

import static fr.bbe.infrastructure.livre.csv.ConstantesCsv.*;

public class RecuperationLivreCsv implements IRecuperationLivre {

    InputStream source;
    CSVFormat formatLecteurCsv;

    @Override
    public List<Livre> recupererCollectionLivres() {
        initialiserLecteurSiNecessaire();
        try (Reader lecteur = new InputStreamReader(source)) {
            CSVParser interpreteur = new CSVParser(lecteur, this.formatLecteurCsv);
            return transformerFichierEnLivres(interpreteur);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Livre recupererLivreParId(Integer identifiantLivre) throws LivreIntrouvableException {
        initialiserLecteurSiNecessaire();
        try (Reader lecteur = new InputStreamReader(source)) {
            CSVParser interpreteur = new CSVParser(lecteur, this.formatLecteurCsv);
            return trouverLigneParIdentifiant(interpreteur, identifiantLivre);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private void initialiserLecteurSiNecessaire() {
        this.source = getClass().getClassLoader().getResourceAsStream(CHEMIN_FICHIER_CSV);
        if (null == source) {
            throw new RuntimeException();
        }
        if (null == formatLecteurCsv) {
            this.formatLecteurCsv = CSVFormat.DEFAULT.builder().setHeader().setSkipHeaderRecord(true).build();
        }
    }

    private List<Livre> transformerFichierEnLivres(CSVParser interpreteur) {
        return interpreteur.getRecords().stream().map(
                record -> {
                    try {
                        return transformerLigneEnLivre(record);
                    } catch (ParseException exception) {
                        throw new RuntimeException(exception);
                    }
                }).toList();
    }

    private Livre trouverLigneParIdentifiant(CSVParser interpreteur, Integer identifiantLivre)
            throws LivreIntrouvableException {
        Optional<Livre> livre = interpreteur.getRecords().stream()
                .filter(ligne ->
                        Objects.equals(ligne.get(COLONNE_IDENTIFIANT), identifiantLivre.toString()))
                .map(ligne -> {
                    try {
                        return this.transformerLigneEnLivre(ligne);
                    } catch (ParseException exception) {
                        throw new RuntimeException(exception);
                    }
                }).findFirst();
        if (livre.isPresent()) {
            return livre.get();
        }
        throw new LivreIntrouvableException(String.format(MESSAGE_ERREUR_LIVRE_INTROUVABLE, identifiantLivre));
    }

    private Livre transformerLigneEnLivre(CSVRecord ligne) throws ParseException {
        return new Livre()
                .setIdentifiant(Integer.parseInt(ligne.get(COLONNE_IDENTIFIANT)))
                .setAuteur(ligne.get(COLONNE_AUTEUR))
                .setDescription(ligne.get(COLONNE_DESCRIPTION))
                .setTitre(ligne.get(COLONNE_TITRE))
                .setDateSortie(LocalDate.parse(ligne.get(COLONNE_DATE_SORTIE),FORMAT_DATE))
                .setNote(Float.parseFloat(ligne.get(COLONNE_NOTE)));
    }
}
