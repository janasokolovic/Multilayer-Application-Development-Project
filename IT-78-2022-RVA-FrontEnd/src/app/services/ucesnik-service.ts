import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Ucesnik } from '../models/ucesnik';

@Injectable({
  providedIn: 'root'
})
export class UcesnikService {
  constructor(private httpClient: HttpClient){}

  public getAllUcesniks() : Observable<any>{
    return this.httpClient.get('http://localhost:8080/ucesniks');
  }
  public createUcesnik(ucesnik : Ucesnik): Observable<any>{
    return this.httpClient.post('http://localhost:8080/ucesnik', ucesnik);
  }
  public updateUcesnik(ucesnik: Ucesnik): Observable<any>{
    return this.httpClient.put(`http://localhost:8080/ucesnik/${ucesnik.id}`, ucesnik);
  }
   public deleteUcesnik(id: number): Observable<any> {
    return this.httpClient.delete(`http://localhost:8080/ucesnik/${id}`, {
      responseType: 'text',
    });
  }
}