import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Rociste } from '../models/rociste';
import { HttpClient } from '@angular/common/http';

@Injectable({
  providedIn: 'root'
})
export class RocisteService {
  constructor(private httpClient: HttpClient) {}

  public getAllRocistes(): Observable<any> {
    return this.httpClient.get('http://localhost:8080/rocistes');
  }

  public getRocisteByPredmet(predmetId: number): Observable<any> {
    return this.httpClient.get(`http://localhost:8080/rociste/predmet/${predmetId}`);
  }

  public createRociste(rociste: Rociste): Observable<any> {
    return this.httpClient.post('http://localhost:8080/rociste', rociste);
  }

  public updateRociste(rociste: Rociste): Observable<any> {
    return this.httpClient.put(
      `http://localhost:8080/rociste/${rociste.id}`,
      rociste
    );
  }

  public deleteRociste(id: number): Observable<any> {
    return this.httpClient.delete(`http://localhost:8080/rociste/${id}`, {
      responseType: 'text',
    });
  }
}