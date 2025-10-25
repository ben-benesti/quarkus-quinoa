import { Commentaire } from "./commentaire.model"

export interface Livre {
  identifiant: number;
  titre: string;
  auteur: string;
  description: string;
  dateSortie: string;
  note: number;
  commentaires: Commentaire[];
}
