import { Component, OnInit } from '@angular/core';
import { Livre } from '../../models/livre.model';
import { Commentaire } from '../../models/commentaire.model';
import { ActivatedRoute,Router } from '@angular/router';
import { LivreStore } from '../../store/livre.store'


@Component({
  selector: 'app-livre',
  templateUrl: './livre.component.html',
  styleUrls: ['./livre.component.css']
})
export class LivreComponent implements OnInit {

    constructor(private router: Router,
                public store: LivreStore) {}

    ngOnInit(): void {
    }
}
