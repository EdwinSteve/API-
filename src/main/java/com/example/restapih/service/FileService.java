package com.example.restapih.service;

import com.example.restapih.model.FileAsset;
import com.example.restapih.model.User;
import com.example.restapih.repository.FileAssetRepository;
import com.example.restapih.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public class FileService {
    private final FileAssetRepository files;
    private final UserRepository users;

    public FileService(FileAssetRepository files, UserRepository users) {
        this.files = files;
        this.users = users;
    }

    @Transactional
    public FileAsset upload(Long ownerId, MultipartFile file) throws IOException {
        User owner = users.findById(ownerId).orElseThrow();
        FileAsset fa = FileAsset.builder()
                .filename(file.getOriginalFilename())
                .contentType(file.getContentType())
                .size(file.getSize())
                .data(file.getBytes())
                .owner(owner)
                .build();
        return files.save(fa);
    }

    public List<FileAsset> listAll() { return files.findAll(); }
    public List<FileAsset> listByUserId(Long userId) { return files.findByOwnerId(userId); }
    public List<FileAsset> listByUsername(String username) { return files.findByOwnerUsername(username); }
    public FileAsset get(Long id) { return files.findById(id).orElseThrow(); }
}
