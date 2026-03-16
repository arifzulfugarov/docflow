package com.example.docflow.repository;

import com.example.docflow.model.DocumentReview;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DocumentReviewRepository extends JpaRepository<DocumentReview, Long> {

    List<DocumentReview> findByDocumentId(Long documentId);

}