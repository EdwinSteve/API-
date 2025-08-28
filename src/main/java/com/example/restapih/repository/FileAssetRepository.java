package com.example.restapih.repository;

import com.example.restapih.model.FileAsset;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FileAssetRepository extends JpaRepository<FileAsset, Long> {
    List<FileAsset> findByOwnerId(Long ownerId);
    List<FileAsset> findByOwnerUsername(String username);
}
