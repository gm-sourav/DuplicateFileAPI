package com.duplicateapi.DuplicateFileAPI;


import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/files")
public class FileController {

    private FileStorageService storageService;
    public FileController(FileStorageService storageService) {
        this.storageService = storageService;
    }

    @PostMapping("/upload")
    public String uploadFile(@RequestBody FileData request) {
        return storageService.uploadFile(request.getFileName(), request.getContent());
    }

    @GetMapping("/all")
    public Object getAllFiles() {
        return storageService.getAllFiles();
    }

}
