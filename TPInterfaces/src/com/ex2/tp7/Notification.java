package com.ex2.tp7;

public interface Notification {
    void send(String recipient, String message);
    int getPriority();
    String getType();
}