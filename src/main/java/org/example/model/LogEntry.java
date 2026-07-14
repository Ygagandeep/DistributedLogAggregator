package org.example.model;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalTime;

public class LogEntry {

    @JsonFormat(pattern = "HH:mm:ss")
    private LocalTime timestamp;
    private String message;
    private String serverName;

    // Default constructor required by Jackson
    public LogEntry() {
    }

    // Parameterized constructor
    public LogEntry(LocalTime timestamp, String message, String serverName) {
        this.timestamp = timestamp;
        this.message = message;
        this.serverName = serverName;
    }

    // Getters and Setters

    public LocalTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalTime timestamp) {
        this.timestamp = timestamp;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getServerName() {
        return serverName;
    }

    public void setServerName(String serverName) {
        this.serverName = serverName;
    }

    @Override
    public String toString() {
        return String.format("[%s] %-8s --> %s",
                timestamp,
                serverName,
                message);
    }
}