package com.fsc.integration.smart.service.dtos.transaction;

public class AuthRequest {

    private String data;
    private String hash;

    public AuthRequest() {
    }

    public AuthRequest(String data, String hash) {
        this.data = data;
        this.hash = hash;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public String getHash() {
        return hash;
    }

    public void setHash(String hash) {
        this.hash = hash;
    }
}
