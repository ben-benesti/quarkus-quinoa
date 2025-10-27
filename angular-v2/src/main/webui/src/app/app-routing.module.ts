import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { LivresComponent } from './components/livres/livres.component';
import { LivreComponent } from './components/livre/livre.component';

const routes: Routes = [
  { path: 'livres', component: LivresComponent },
  { path: 'livre/:idLivre', component: LivreComponent}
  ];

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule]
})
export class AppRoutingModule { }
