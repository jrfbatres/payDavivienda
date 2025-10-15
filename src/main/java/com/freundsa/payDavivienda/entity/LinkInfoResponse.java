package com.freundsa.payDavivienda.entity;

import java.util.List;

public class LinkInfoResponse {
    private String status;
    private String message;
    private LinkInfo link;
    private List<PaymentInfo> payments;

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

    public LinkInfo getLink() {
        return link;
    }

    public void setLink(LinkInfo link) {
        this.link = link;
    }

    public List<PaymentInfo> getPayments() {
        return payments;
    }

    public void setPayments(List<PaymentInfo> payments) {
        this.payments = payments;
    }
}
