import { Component, OnInit, inject, signal } from '@angular/core';
import { DynamicForm } from './components/dynamic-form/dynamic-form';
import { FormContract } from './models/form-contract.model';
import { FormContractService } from './services/form-contract.service';

@Component({
  selector: 'app-root',
  imports: [DynamicForm],
  templateUrl: './app.html',
  styleUrl: './app.scss',
})
export class App implements OnInit {
  private readonly formService = inject(FormContractService);

  contract = signal<FormContract | null>(null);
  isLoading = signal(true);
  errorMessage = signal<string | null>(null);
  submitMessage = signal<string | null>(null);

  ngOnInit(): void {
    this.loadContract('form-1');
  }

  onFormSubmit(payload: Record<string, unknown>): void {
    const currentContract = this.contract();
    if (!currentContract) return;

    this.formService.submitForm(currentContract.id, payload).subscribe({
      next: () => this.submitMessage.set('Formulário enviado com sucesso!'),
      error: () => this.errorMessage.set('Erro ao enviar o formulário.'),
    });
  }

  private loadContract(formId: string): void {
    this.isLoading.set(true);
    this.errorMessage.set(null);

    this.formService.getFormContract(formId).subscribe({
      next: (data) => {
        this.contract.set(data);
        this.isLoading.set(false);
      },
      error: () => {
        this.errorMessage.set('Não foi possível carregar o formulário.');
        this.isLoading.set(false);
      },
    });
  }
}