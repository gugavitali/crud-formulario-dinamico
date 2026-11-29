import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { FormContract } from '../models/form-contract.model';

@Injectable({
  providedIn: 'root',
})
export class FormContractService {
  private readonly http = inject(HttpClient);
  private readonly apiUrl = 'http://localhost:8080/api/forms';

  getFormContract(formId: string): Observable<FormContract> {
    return this.http.get<FormContract>(`${this.apiUrl}/${formId}`);
  }

  submitForm(formId: string, payload: Record<string, unknown>): Observable<void> {
    return this.http.post<void>(`${this.apiUrl}/${formId}/submissions`, payload);
  }
}