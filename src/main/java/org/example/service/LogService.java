package org.example.service;

import org.example.model.LogEntry;

import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.LinkedList;

public class LogService {

    private final FileOperation fileOperation;

    public LogService() {
        fileOperation = new FileOperation();
    }

    /**
     * Adds a log to the selected server.
     */
    public void addLog(String serverName, String time, String message) {

        try {

            LocalTime timestamp = LocalTime.parse(time);

            LogEntry logEntry = new LogEntry(timestamp, message, serverName);

            fileOperation.addLog(serverName, logEntry);

            System.out.println("\n=================================");
            System.out.println("Log Added Successfully.");
            System.out.println("=================================\n");

        } catch (DateTimeParseException e) {

            System.out.println("\nInvalid Time Format.");
            System.out.println("Use HH:mm:ss");
            System.out.println("Example : 10:05:30\n");

        }

    }

    /**
     * Returns all logs of one server.
     */
    public LinkedList<LogEntry> getLogs(String serverName) {

        return fileOperation.readLogs(serverName);

    }

}