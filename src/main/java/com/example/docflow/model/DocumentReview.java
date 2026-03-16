package com.example.docflow.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "document_reviews")
@Getter
@Setter
public class DocumentReview {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "review_id")
    private Long reviewId;

    @Column(name = "document_id", nullable = false)
    private Long documentId;

    @Column(name = "reviewer_name", nullable = false)
    private String reviewerName;

    @Column(name = "action", nullable = false)
    private String action;

    @Column(name = "comment")
    private String comment;

    @Column(name = "created_at", insertable = false, updatable = false)
    private LocalDateTime createdAt;
}