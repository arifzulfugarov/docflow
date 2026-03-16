package com.example.docflow.controller;

import com.example.docflow.dto.ApproveDocumentRequest;
import com.example.docflow.dto.CreateDocumentRequest;
import com.example.docflow.dto.DocumentResponse;
import com.example.docflow.model.AuditLog;
import com.example.docflow.service.DocumentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/documents")
@Tag(name = "Documents", description = "Document submission and approval endpoints")
public class DocumentController {

    private final DocumentService documentService;

    public DocumentController(DocumentService documentService) {
        this.documentService = documentService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Create document", description = "Creates document metadata and stores structured JSON payload")
    public DocumentResponse createDocument(@Valid @RequestBody CreateDocumentRequest request) {
        return documentService.createDocument(request);
    }

    @GetMapping("/{documentId}")
    @Operation(summary = "Get document by id", description = "Returns a document by primary key")
    public DocumentResponse getDocumentById(@PathVariable Long documentId) {
        return documentService.getDocumentById(documentId);
    }

    @PostMapping("/{documentId}/approve")
    @Operation(summary = "Approve document", description = "Approves a document and creates review and audit records")
        public DocumentResponse approveDocument(
            @PathVariable Long documentId,
            @Valid @RequestBody ApproveDocumentRequest request
    ) {
        return documentService.approveDocument(documentId, request);
    }

    @GetMapping("/{documentId}/audit-logs")
    @Operation(summary = "Get document audit logs", description = "Returns audit trail entries for a document")
    public List<AuditLog> getDocumentAuditLogs(@PathVariable Long documentId) {
        return documentService.getAuditLogsForDocument(documentId);
    }
}
