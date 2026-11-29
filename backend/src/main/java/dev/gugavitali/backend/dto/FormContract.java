package dev.gugavitali.backend.dto;

import java.util.List;

public record FormContract(
        String id,
        String title,
        List<FormComponentContract> components
) {}