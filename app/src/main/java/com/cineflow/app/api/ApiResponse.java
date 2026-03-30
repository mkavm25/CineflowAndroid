package com.cineflow.app.api;

import com.google.gson.annotations.SerializedName;

public class ApiResponse<T> {
    private boolean success;
    private String message;
    private T user;
    
    public boolean isSuccess() { return success; }
    public void setSuccess(boolean success) { this.success = success; }
    
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    
    public T getUser() { return user; }
    public void setUser(T user) { this.user = user; }
}