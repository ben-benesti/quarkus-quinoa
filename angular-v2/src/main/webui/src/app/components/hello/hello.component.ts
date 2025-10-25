import { Component, OnInit } from '@angular/core';
import { HelloService } from '../../services/hello.service'

@Component({
  selector: 'app-hello',
  templateUrl: './hello.component.html',
  styleUrls: ['./hello.component.css']
})
export class HelloComponent implements OnInit {
    message: string = ""

    constructor(private helloService: HelloService) {}

    ngOnInit(): void {
      this.helloService.getMessage().subscribe({

        next: (data) => {console.log(data); this.message = data},
        error: (err) => console.error("Erreur lors de l'appel au back", err)
       });
    }
}
