package com.example.docflow.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ApproveDocumentRequest {

    @NotBlank
    private String reviewerName;

    @NotBlank
    private String comment;
}