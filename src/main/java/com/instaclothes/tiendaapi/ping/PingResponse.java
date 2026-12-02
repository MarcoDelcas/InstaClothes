package com.instaclothes.tiendaapi.ping;

public class PingResponse {
    private final String status;

    public PingResponse(String status) {
        this.status = status;
    }
    public String getStatus() {
        return status;
    }
}
