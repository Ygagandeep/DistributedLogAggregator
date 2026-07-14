package org.example.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.example.model.LogEntry;

import java.io.File;
import java.io.IOException;
import java.util.LinkedList;

public class FileOperation {

    private static final String LOG_FOLDER = "logs";

    private final ObjectMapper objectMapper;

    public FileOperation() {

        objectMapper = new ObjectMapper();

        objectMapper.registerModule(new JavaTimeModule());

        objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

        createLogFolder();

    }

    /**
     * Creates logs folder automatically.
     */
    private void createLogFolder() {

        File folder = new File(LOG_FOLDER);

        if (!folder.exists()) {

            folder.mkdirs();

        }

    }

    /**
     * Returns server JSON file.
     */
    private File getServerFile(String serverName) {

        return new File(LOG_FOLDER + File.separator + serverName + ".json");

    }

    /**
     * Read all logs from one server.
     */
    public LinkedList<LogEntry> readLogs(String serverName) {

        File file = getServerFile(serverName);

        if (!file.exists() || file.length() == 0) {

            return new LinkedList<>();

        }

        try {

            return objectMapper.readValue(
                    file,
                    new TypeReference<LinkedList<LogEntry>>() {
                    });

        } catch (IOException e) {

            System.out.println("Unable to read " + serverName + " logs.");

            return new LinkedList<>();

        }

    }

    /**
     * Write complete list back into JSON.
     */
    public void writeLogs(String serverName,
                          LinkedList<LogEntry> logs) {

        File file = getServerFile(serverName);

        try {

            objectMapper.writerWithDefaultPrettyPrinter()
                    .writeValue(file, logs);

        } catch (IOException e) {

            System.out.println("Unable to write logs.");

        }

    }

    /**
     * Add one new log.
     */
    public void addLog(String serverName,
                       LogEntry logEntry) {

        LinkedList<LogEntry> logs = readLogs(serverName);

        logs.add(logEntry);

        writeLogs(serverName, logs);

    }

}