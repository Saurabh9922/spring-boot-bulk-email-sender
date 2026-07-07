package com.saurabh.bulkemail.model;

import java.util.ArrayList;
import java.util.List;

public class EmailResult {

    private int totalEmails;

    private int successCount;

    private int failedCount;

    private List<String> successEmails = new ArrayList<>();

    private List<String> failedEmails = new ArrayList<>();

    public EmailResult() {
    }

    public int getTotalEmails() {
        return totalEmails;
    }

    public void setTotalEmails(int totalEmails) {
        this.totalEmails = totalEmails;
    }

    public int getSuccessCount() {
        return successCount;
    }

    public void setSuccessCount(int successCount) {
        this.successCount = successCount;
    }

    public int getFailedCount() {
        return failedCount;
    }

    public void setFailedCount(int failedCount) {
        this.failedCount = failedCount;
    }

    public List<String> getSuccessEmails() {
        return successEmails;
    }

    public void setSuccessEmails(List<String> successEmails) {
        this.successEmails = successEmails;
    }

    public List<String> getFailedEmails() {
        return failedEmails;
    }

    public void setFailedEmails(List<String> failedEmails) {
        this.failedEmails = failedEmails;
    }

}