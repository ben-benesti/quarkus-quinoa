import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Livre } from '../models/livre.model';

@Injectable({
  providedIn: 'root'
})
export class HelloService {
  private apiUrl = "http://localhost:8080/livres";

  constructor(private http: HttpClient) {}

  getMessage(): Observable<Livre[]> {
    return this.http.get<Livre[]>(this.apiUrl);
  }
}
