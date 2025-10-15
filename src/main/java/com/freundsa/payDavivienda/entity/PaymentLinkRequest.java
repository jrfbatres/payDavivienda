package com.freundsa.payDavivienda.entity;

public class PaymentLinkRequest {
    private LinkRequest link;
    private Customer customer;
    private Product product;
    private Payment payment;

    // Getters and Setters
    public LinkRequest getLink() {
        return link;
    }

    public void setLink(LinkRequest link) {
        this.link = link;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public Payment getPayment() {
        return payment;
    }

    public void setPayment(Payment payment) {
        this.payment = payment;
    }
}
