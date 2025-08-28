package com.example.restapih.controller;

import com.example.restapih.model.FileAsset;
import com.example.restapih.model.User;
import com.example.restapih.service.FileService;
import com.example.restapih.service.UserService;
import org.springframework.http.*;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/files")
public class FileController {
    private final FileService files;
    private final UserService users;
    public FileController(FileService files, UserService users){ this.files = files; this.users = users; }

    @PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> upload(@AuthenticationPrincipal UserDetails me,
                                   @RequestParam("file") MultipartFile file) throws IOException {
        User owner = users.findByUsername(me.getUsername());
        var saved = files.upload(owner.getId(), file);
        return ResponseEntity.ok().body(saved.getId());
    }

    @GetMapping public List<FileAsset> all(){ return files.listAll(); }

    @GetMapping("/by-user-id/{userId}")
    public List<FileAsset> byUserId(@PathVariable Long userId){ return files.listByUserId(userId); }

    @GetMapping("/by-username/{username}")
    public List<FileAsset> byUsername(@PathVariable String username){ return files.listByUsername(username); }

    @GetMapping("/{id}")
    public ResponseEntity<byte[]> download(@PathVariable Long id){
        var f = files.get(id);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\""+f.getFilename()+"\"")
                .contentType(MediaType.parseMediaType(f.getContentType()==null? MediaType.APPLICATION_OCTET_STREAM_VALUE : f.getContentType()))
                .body(f.getData());
    }
}
