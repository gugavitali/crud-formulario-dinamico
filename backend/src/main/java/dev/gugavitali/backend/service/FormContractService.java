package dev.gugavitali.backend.service;

import dev.gugavitali.backend.dto.ComponentDetails;
import dev.gugavitali.backend.dto.ComponentType;
import dev.gugavitali.backend.dto.FormComponentContract;
import dev.gugavitali.backend.dto.FormContract;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;

@Service
public class FormContractService {

    private static final Logger log = LoggerFactory.getLogger(FormContractService.class);

    private final Map<String, FormContract> contracts;
    private final List<Map<String, Object>> submissions = new CopyOnWriteArrayList<>();

    public FormContractService() {
        FormContract serviceOrderForm = new FormContract(
                "form-1",
                "Ordem de Serviço (via Spring Boot)",
                List.of(
                        new FormComponentContract(
                                "field-tech",
                                ComponentType.TEXT,
                                "Técnico Responsável",
                                new ComponentDetails(6, true, null)
                        ),
                        new FormComponentContract(
                                "field-priority",
                                ComponentType.COMBOBOX,
                                "Prioridade",
                                new ComponentDetails(6, true, List.of("Baixa", "Média", "Alta"))
                        ),
                        new FormComponentContract(
                                "field-notes",
                                ComponentType.TEXT,
                                "Observações",
                                new ComponentDetails(12, false, null)
                        )
                )
        );

        this.contracts = Map.of(serviceOrderForm.id(), serviceOrderForm);
    }

    public Optional<FormContract> findById(String formId) {
        return Optional.ofNullable(contracts.get(formId));
    }

    public boolean saveSubmission(String formId, Map<String, Object> payload) {
        if (!contracts.containsKey(formId)) {
            return false;
        }
        submissions.add(payload);
        log.info("Submissão recebida para o formulário [{}]: {}", formId, payload);
        return true;
    }
}
