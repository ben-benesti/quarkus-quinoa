import { Injectable, signal } from '@angular/core';
import { Livre } from '../models/livre.model';
import { Commentaire } from '../models/commentaire.model';

@Injectable({ providedIn: 'root' })
export class LivreStore {
  livreActif = signal<Livre | null>(null);
  commentaires = signal<Commentaire[]>([]);
}
