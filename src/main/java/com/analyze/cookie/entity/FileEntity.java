package com.analyze.cookie.entity;

import javafx.beans.property.SimpleStringProperty;

public class FileEntity {

    private SimpleStringProperty fileName;

    private SimpleStringProperty filePath;

    private SimpleStringProperty fileSize;

    private SimpleStringProperty fileTime;

    private SimpleStringProperty fileType;

    private SimpleStringProperty fileStatus;


    public FileEntity(String fileName, String filePath, String fileSize, String fileTime, String fileType, String fileStatus) {
        this.fileName = new SimpleStringProperty(fileName);
        this.filePath = new SimpleStringProperty(filePath);
        this.fileSize = new  SimpleStringProperty(fileSize);
        this.fileTime = new  SimpleStringProperty(fileTime);
        this.fileType = new  SimpleStringProperty(fileType);
        this.fileStatus = new   SimpleStringProperty(fileStatus);
    }

    public FileEntity() {

    }

    public String getFileName() {
        return fileName.get();
    }

    public SimpleStringProperty fileNameProperty() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = new SimpleStringProperty(fileName);
    }

    public String getFilePath() {
        return filePath.get();
    }

    public SimpleStringProperty filePathProperty() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath.set(filePath);
    }

    public String getFileSize() {
        return fileSize.get();
    }

    public SimpleStringProperty fileSizeProperty() {
        return fileSize;
    }

    public void setFileSize(String fileSize) {
        this.fileSize.set(fileSize);
    }

    public String getFileTime() {
        return fileTime.get();
    }

    public SimpleStringProperty fileTimeProperty() {
        return fileTime;
    }

    public void setFileTime(String fileTime) {
        this.fileTime.set(fileTime);
    }

    public String getFileType() {
        return fileType.get();
    }

    public SimpleStringProperty fileTypeProperty() {
        return fileType;
    }

    public void setFileType(String fileType) {
        this.fileType.set(fileType);
    }

    public String getFileStatus() {
        return fileStatus.get();
    }

    public SimpleStringProperty fileStatusProperty() {
        return fileStatus;
    }

    public void setFileStatus(String fileStatus) {
        this.fileStatus.set(fileStatus);
    }
}
