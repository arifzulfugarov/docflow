package com.example.docflow.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.Map;

@Getter
@Setter
public class DocumentResponse {

    private Long documentId;
    private Long customerId;
    private String documentType;
    private String title;
    private Map<String, Object> payload;
    private String status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
