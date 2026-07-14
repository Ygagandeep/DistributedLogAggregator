package org.example.comparator;

import org.example.model.LogEntry;

import java.util.Comparator;

public class LogTimestampComparator implements Comparator<LogEntry> {

    @Override
    public int compare(LogEntry log1, LogEntry log2) {
        return log1.getTimestamp().compareTo(log2.getTimestamp());
    }
}