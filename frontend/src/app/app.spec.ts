import { TestBed } from '@angular/core/testing';
import { of, throwError } from 'rxjs';
import { App } from './app';
import { FormContractService } from './services/form-contract.service';
import { createMockFormContract } from './mocks/form-contract.mock';

describe('App', () => {
  async function setup(serviceMock: Partial<FormContractService>) {
    await TestBed.configureTestingModule({
      imports: [App],
      providers: [{ provide: FormContractService, useValue: serviceMock }],
    }).compileComponents();

    const fixture = TestBed.createComponent(App);
    fixture.detectChanges();
    return {
      fixture,
      compiled: fixture.nativeElement as HTMLElement,
    };
  }

  it('should render the dynamic form when the contract loads', async () => {
    const { compiled } = await setup({
      getFormContract: () => of(createMockFormContract()),
    });

    expect(compiled.querySelector('app-dynamic-form')).toBeTruthy();
  });

  it('should show an error message when loading the contract fails', async () => {
    const { compiled } = await setup({
      getFormContract: () => throwError(() => new Error('Network error')),
    });

    expect(compiled.querySelector('[data-testid="error-state"]')?.textContent).toContain(
      'Não foi possível carregar o formulário.'
    );
  });
});