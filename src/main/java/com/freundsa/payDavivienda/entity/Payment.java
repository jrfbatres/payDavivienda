package com.freundsa.payDavivienda.entity;

public class Payment {
    private String trxs;
    private String term;
    private String actions;

    // Getters and Setters
    public String getTrxs() {
        return trxs;
    }

    public void setTrxs(String trxs) {
        this.trxs = trxs;
    }

    public String getTerm() {
        return term;
    }

    public void setTerm(String term) {
        this.term = term;
    }

    public String getActions() {
        return actions;
    }

    public void setActions(String actions) {
        this.actions = actions;
    }
}
