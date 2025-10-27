import { Component, OnInit } from '@angular/core';
import { LivreService } from '../../services/livre.service'
import { CommentaireService } from '../../services/commentaire.service'
import { LivreStore } from '../../store/livre.store'
import { Livre } from '../../models/livre.model';
import { signal } from '@angular/core';
declare var bootstrap: any;
@Component({
  selector: 'app-livres',
  templateUrl: './livres.component.html',
  styleUrls: ['./livres.component.css']
})
export class LivresComponent implements OnInit {
    livres = signal<Livre[]>([]);

    constructor(private livreService: LivreService,
                private commentaireService: CommentaireService,
                private store: LivreStore) {}

    ngOnInit(): void {
      this.livreService.getLivres().subscribe({
        next: (data) => { this.livres.set(data);},
        error: (err) => console.error("Erreur lors de l'appel au back", err)
       });
    }

   afficherLivre(livre: Livre) {
      this.store.livreActif.set(livre);
      console.log(this.store.livreActif())
      this.commentaireService.getCommentairesPourUnLivre(livre.identifiant).subscribe(data => {
        this.store.commentaires.set(data);
      });

      const canvas = document.getElementById('offcanvasLivre');
      if (canvas) new bootstrap.Offcanvas(canvas).show();
    }


}
