package fr.bbe.infrastructure.livre.postgre;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.experimental.Accessors;

import java.time.LocalDate;

@Entity
@Data
@Accessors(chain = true)
@Table(name = "livres")
public class LivreEntity extends PanacheEntityBase {
    @Id
    private Integer identifiant;
    private String titre;
    private String auteur;
    private String description;
    private LocalDate dateSortie;
    private Float note;
}
