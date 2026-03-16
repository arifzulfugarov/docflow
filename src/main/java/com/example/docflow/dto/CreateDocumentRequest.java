package com.example.docflow.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.Map;

@Getter
@Setter
public class CreateDocumentRequest {

    @NotNull
    private Long customerId;

    @NotBlank
    private String documentType;

    @NotBlank
    private String title;

    @NotNull
    private Map<String, Object> payload;
}