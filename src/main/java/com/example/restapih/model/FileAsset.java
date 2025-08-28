package com.example.restapih.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
@Entity
@Table(name = "files")
public class FileAsset {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false)
    private String filename;

    private String contentType;

    private long size;

    @Lob
    @Basic(fetch = FetchType.LAZY)
    @Column(columnDefinition = "bytea")
    private byte[] data;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private User owner;

    @CreationTimestamp
    private Instant uploadedAt;
}
