package com.saurabh.bulkemail.model;

import org.springframework.web.multipart.MultipartFile;

public class EmailRequest {

    private String subject;

    private String message;

    private MultipartFile csvFile;

    public EmailRequest() {

    }

    public EmailRequest(String subject, String message, MultipartFile csvFile) {
        this.subject = subject;
        this.message = message;
        this.csvFile = csvFile;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public MultipartFile getCsvFile() {
        return csvFile;
    }

    public void setCsvFile(MultipartFile csvFile) {
        this.csvFile = csvFile;
    }

}