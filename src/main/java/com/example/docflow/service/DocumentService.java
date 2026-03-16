package com.example.docflow.service;

import com.example.docflow.dto.ApproveDocumentRequest;
import com.example.docflow.dto.CreateDocumentRequest;
import com.example.docflow.dto.DocumentResponse;
import com.example.docflow.model.AuditLog;
import com.example.docflow.model.Document;
import com.example.docflow.model.DocumentReview;
import com.example.docflow.repository.AuditLogRepository;
import com.example.docflow.repository.CustomerRepository;
import com.example.docflow.repository.DocumentRepository;
import com.example.docflow.repository.DocumentReviewRepository;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

import static org.springframework.http.HttpStatus.CONFLICT;
import static org.springframework.http.HttpStatus.NOT_FOUND;

@Service
public class DocumentService {

    private final DocumentRepository documentRepository;
    private final DocumentReviewRepository documentReviewRepository;
    private final AuditLogRepository auditLogRepository;
    private final CustomerRepository customerRepository;
    private final ObjectMapper objectMapper;

    public DocumentService(
            DocumentRepository documentRepository,
            DocumentReviewRepository documentReviewRepository,
            AuditLogRepository auditLogRepository,
            CustomerRepository customerRepository,
            ObjectMapper objectMapper
    ) {
        this.documentRepository = documentRepository;
        this.documentReviewRepository = documentReviewRepository;
        this.auditLogRepository = auditLogRepository;
        this.customerRepository = customerRepository;
        this.objectMapper = objectMapper;
    }

    @Transactional
    public DocumentResponse createDocument(CreateDocumentRequest request) {
        if (!customerRepository.existsById(request.getCustomerId())) {
            throw new ResponseStatusException(NOT_FOUND, "Customer not found: " + request.getCustomerId());
        }

        Document document = new Document();
        document.setCustomerId(request.getCustomerId());
        document.setDocumentType(request.getDocumentType());
        document.setTitle(request.getTitle());
        document.setPayloadJson(serializePayload(request));
        document.setStatus("DRAFT");

        Document saved = documentRepository.save(document);

        AuditLog log = new AuditLog();
        log.setDocumentId(saved.getDocumentId());
        log.setEventType("DOCUMENT_CREATED");
        log.setEventMessage("Document created in DRAFT status");
        auditLogRepository.save(log);

        return toResponse(saved);
    }

    public DocumentResponse getDocumentById(Long documentId) {
        Document document = documentRepository.findById(documentId)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Document not found: " + documentId));
        return toResponse(document);
    }

    @Transactional
    public DocumentResponse approveDocument(Long documentId, ApproveDocumentRequest request) {
        Document document = documentRepository.findById(documentId)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Document not found: " + documentId));

        if ("APPROVED".equalsIgnoreCase(document.getStatus())) {
            throw new ResponseStatusException(CONFLICT, "Document already approved: " + documentId);
        }

        document.setStatus("APPROVED");
        Document saved = documentRepository.save(document);

        DocumentReview review = new DocumentReview();
        review.setDocumentId(documentId);
        review.setReviewerName(request.getReviewerName());
        review.setAction("APPROVED");
        review.setComment(request.getComment());
        documentReviewRepository.save(review);

        AuditLog log = new AuditLog();
        log.setDocumentId(documentId);
        log.setEventType("DOCUMENT_APPROVED");
        log.setEventMessage("Document approved by " + request.getReviewerName());
        auditLogRepository.save(log);

        return toResponse(saved);
    }

    public List<AuditLog> getAuditLogsForDocument(Long documentId) {
        return auditLogRepository.findByDocumentId(documentId);
    }

    private String serializePayload(CreateDocumentRequest request) {
        try {
            return objectMapper.writeValueAsString(request.getPayload());
        } catch (JsonProcessingException e) {
            throw new ResponseStatusException(CONFLICT, "Invalid payload JSON format");
        }
    }

    private DocumentResponse toResponse(Document document) {
        DocumentResponse response = new DocumentResponse();
        response.setDocumentId(document.getDocumentId());
        response.setCustomerId(document.getCustomerId());
        response.setDocumentType(document.getDocumentType());
        response.setTitle(document.getTitle());
        response.setPayload(deserializePayload(document.getPayloadJson()));
        response.setStatus(document.getStatus());
        response.setCreatedAt(document.getCreatedAt());
        response.setUpdatedAt(document.getUpdatedAt());
        return response;
    }

    private java.util.Map<String, Object> deserializePayload(String payloadJson) {
        try {
            return objectMapper.readValue(payloadJson, new TypeReference<>() { });
        } catch (JsonProcessingException e) {
            throw new ResponseStatusException(CONFLICT, "Stored payload JSON is invalid");
        }
    }
}
