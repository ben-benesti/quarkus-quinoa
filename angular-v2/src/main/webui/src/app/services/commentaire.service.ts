import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Commentaire } from '../models/commentaire.model';

@Injectable({
  providedIn: 'root'
})
export class CommentaireService {
  private baseUrl : string = "http://localhost:8080";
  private livresRessource : string = "/commentaires";

  constructor(private http: HttpClient) {}

  getCommentairesPourUnLivre(identifiantLivre : number): Observable<Commentaire[]> {
      return this.http.get<Commentaire[]>(this.baseUrl + this.livresRessource + "/" + identifiantLivre);
    }
}
