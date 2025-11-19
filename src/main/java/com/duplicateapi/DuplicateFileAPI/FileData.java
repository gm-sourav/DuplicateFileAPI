package com.duplicateapi.DuplicateFileAPI;

public class FileData {
    String fileName;
    String content;

    public FileData(String fileName, String content) {
        this.fileName = fileName;
        this.content = content;
    }
    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getContent() {
        return content;
    }


}


