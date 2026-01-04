package com.example.legalnect.Users.chatbot;

public class ChatMessage {
    private String sender; // "user" or "bot" or "typing"
    private String message;

    public ChatMessage(String sender, String message) {
        this.sender = sender;
        this.message = message;
    }

    public String getSender() { return sender; }
    public String getMessage() { return message; }
}
