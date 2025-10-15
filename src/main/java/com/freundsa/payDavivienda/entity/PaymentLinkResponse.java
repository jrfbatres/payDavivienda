package com.freundsa.payDavivienda.entity;

public class PaymentLinkResponse {
    private String status;
    private String message;
    private LinkResponse link;

    // Getters and Setters
    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public LinkResponse getLink() {
        return link;
    }

    public void setLink(LinkResponse link) {
        this.link = link;
    }
}
