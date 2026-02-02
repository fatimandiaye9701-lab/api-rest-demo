package com.distributed.networking.model;

public class ErreurAPI {
    private int code;
    private String message;
    private String details;
    private String timestamp;
    
    public ErreurAPI(int code, String message, String details) {
        this.code = code;
        this.message = message;
        this.details = details;
        this.timestamp = java.time.LocalDateTime.now().toString();
    }
    
    // Getters
    public int getCode() { return code; }
    public String getMessage() { return message; }
    public String getDetails() { return details; }
    public String getTimestamp() { return timestamp; }
    
    // Setters
    public void setCode(int code) { this.code = code; }
    public void setMessage(String message) { this.message = message; }
    public void setDetails(String details) { this.details = details; }
    public void setTimestamp(String timestamp) { this.timestamp = timestamp; }
}