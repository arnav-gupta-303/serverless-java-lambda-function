package com.example.lambda;

public class Response {
    private String message;
    private String feeling;

    public Response() {
    }

    public Response(String feeling, String message) {
        this.feeling = feeling;
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getFeeling() {
        return feeling;
    }

    public void setFeeling(String feeling) {
        this.feeling = feeling;
    }
}
