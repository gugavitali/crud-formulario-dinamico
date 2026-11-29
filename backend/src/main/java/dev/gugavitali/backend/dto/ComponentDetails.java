package dev.gugavitali.backend.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record ComponentDetails(
        int gridSpan,
        boolean required,
        List<String> options
) {}
