import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Livre } from '../models/livre.model';

@Injectable({
  providedIn: 'root'
})
export class LivreService {
  private baseUrl : string = "http://localhost:8080";
  private livresRessource : string = "/livres";

  constructor(private http: HttpClient) {}

  getLivres(): Observable<Livre[]> {
    return this.http.get<Livre[]>(this.baseUrl + this.livresRessource);
  }

  getLivre(identifiantLivre : string): Observable<Livre> {
      return this.http.get<Livre>(this.baseUrl + this.livresRessource + "/" + identifiantLivre);
    }
}
