package dev.gugavitali.backend.controller;

import dev.gugavitali.backend.dto.FormContract;
import dev.gugavitali.backend.service.FormContractService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/forms")
public class FormContractController {

    private final FormContractService formContractService;

    public FormContractController(FormContractService formContractService) {
        this.formContractService = formContractService;
    }

    @GetMapping("/{formId}")
    public ResponseEntity<FormContract> getFormContract(@PathVariable String formId) {
        return formContractService.findById(formId)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping("/{formId}/submissions")
    public ResponseEntity<Void> submitForm(
            @PathVariable String formId,
            @RequestBody Map<String, Object> payload
    ) {
        boolean saved = formContractService.saveSubmission(formId, payload);
        if (!saved) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
}
