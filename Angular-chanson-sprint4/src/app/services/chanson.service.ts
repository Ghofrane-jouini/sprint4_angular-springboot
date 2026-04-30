import { Injectable } from '@angular/core';
import { Chanson } from '../model/chanson.model';
import { Observable } from 'rxjs';
import { HttpClient, HttpHeaders } from '@angular/common/http';

const httpOptions = {
  headers: new HttpHeaders({ 'Content-Type': 'application/json' })
};

@Injectable({
  providedIn: 'root'
})
export class ChansonService {
  apiURL: string = 'http://localhost:8083/chansons/api/all';

  chansons!: Chanson[];

  constructor(private http: HttpClient) {}

  listeChansons(): Observable<Chanson[]> {
    return this.http.get<Chanson[]>(this.apiURL);
  }
}
