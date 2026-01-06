package com.example.lambda;

public class Request {
    private int emoji_type;
    private String message;

    public Request() {
    }

    public Request(int emoji_type, String message) {
        this.emoji_type = emoji_type;
        this.message = message;
    }

    public int getEmoji_type() {
        return emoji_type;
    }

    public void setEmoji_type(int emoji_type) {
        this.emoji_type = emoji_type;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
