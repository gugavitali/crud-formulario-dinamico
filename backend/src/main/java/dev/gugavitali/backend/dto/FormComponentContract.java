package dev.gugavitali.backend.dto;

public record FormComponentContract(
        String id,
        ComponentType type,
        String label,
        ComponentDetails details
) {}
