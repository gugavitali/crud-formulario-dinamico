import { TestBed } from '@angular/core/testing';
import { provideHttpClient } from '@angular/common/http';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { FormContractService } from './form-contract.service';
import { createMockFormContract } from '../mocks/form-contract.mock';
import { FormContract } from '../models/form-contract.model';

describe('FormContractService', () => {
  let service: FormContractService;
  let httpTesting: HttpTestingController;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClient(), provideHttpClientTesting()],
    });

    service = TestBed.inject(FormContractService);
    httpTesting = TestBed.inject(HttpTestingController);
  });

  afterEach(() => {
    httpTesting.verify();
  });

  it('should fetch a form contract by id via GET', () => {
    const mockContract = createMockFormContract();
    let result: FormContract | undefined;

    service.getFormContract('form-1').subscribe((data) => {
      result = data;
    });

    const req = httpTesting.expectOne('http://localhost:8080/api/forms/form-1');
    expect(req.request.method).toBe('GET');

    req.flush(mockContract);
    expect(result).toEqual(mockContract);
  });

  it('should send form payload via POST', () => {
    const payload = { 'field-tech': 'Gustavo', 'field-priority': 'Alta' };
    let completed = false;

    service.submitForm('form-1', payload).subscribe(() => {
      completed = true;
    });

    const req = httpTesting.expectOne('http://localhost:8080/api/forms/form-1/submissions');
    expect(req.request.method).toBe('POST');
    expect(req.request.body).toEqual(payload);

    req.flush(null);
    expect(completed).toBe(true);
  });
});