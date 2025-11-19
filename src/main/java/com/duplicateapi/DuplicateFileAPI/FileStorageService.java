package com.duplicateapi.DuplicateFileAPI;

import org.springframework.stereotype.Service;

import java.util.HashMap;

@Service
public class FileStorageService {
    private HashMap<String, FileData> Storage = new HashMap<>();

    private String generateHash(String content) {
        return String.valueOf(content.hashCode());

    }

    public String uploadFile(String fileName, String content) {
    String hash = generateHash(content);

    if (Storage.containsKey(hash)){
        FileData existingFile = Storage.get(hash);
        return "Duplicate file! Already exists as: " + existingFile.getFileName();

    } else{
        FileData newFile = new FileData(fileName, content);
        Storage.put(hash, newFile);
        return "File successfully uploaded!";
    }


    }

    public HashMap<String , FileData> getAllFiles(){
        return Storage;
    }
}