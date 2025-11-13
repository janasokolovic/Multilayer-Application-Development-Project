import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Predmet } from '../models/predmet';

@Injectable({
  providedIn: 'root'
})
export class PredmetService {
  constructor(private httpClient: HttpClient) {}

  public getAllPredmets(): Observable<any> {
    return this.httpClient.get('http://localhost:8080/predmets');
  }

  public createPredmet(predmet: Predmet): Observable<any> {
    return this.httpClient.post('http://localhost:8080/predmet', predmet);
  }

  public updatePredmet(predmet: Predmet): Observable<any> {
    return this.httpClient.put(`http://localhost:8080/predmet/${predmet.id}`, predmet);
  }

  public deletePredmet(id: number): Observable<any> {
    return this.httpClient.delete(`http://localhost:8080/predmet/${id}`, {
      responseType: 'text',
    });
  }
}