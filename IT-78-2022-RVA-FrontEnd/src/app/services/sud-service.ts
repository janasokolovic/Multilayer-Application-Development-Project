import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Sud } from '../models/sud';

@Injectable({
  providedIn: 'root'
})
export class SudService {

  constructor(private httpClient: HttpClient){}

  public getAllSuds(): Observable<any>{
    return this.httpClient.get('http://localhost:8080/suds');
  }

  public createSud(sud:Sud): Observable<any>{
    return this.httpClient.post('http://localhost:8080/sud',sud);
  }

  public updateSud(sud:Sud) : Observable<any>{
    return this.httpClient.put(`http://localhost:8080/sud/${sud.id}`,sud);
  }
  public deleteSud(id:number): Observable<any>{
    return this.httpClient.delete(`http://localhost:8080/sud/${id}`,{responseType: 'text'});
  }
  
  
}