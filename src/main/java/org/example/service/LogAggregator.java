package org.example.service;

import org.example.model.LogEntry;

import java.util.LinkedList;
import java.util.PriorityQueue;

public class LogAggregator {

    private final LogService logService;

    public LogAggregator() {
        logService = new LogService();
    }

    /**
     * Helper class used by PriorityQueue.
     * Stores the current log and the stream it belongs to.
     */
    private static class StreamNode implements Comparable<StreamNode> {

        private final LogEntry logEntry;
        private final LinkedList<LogEntry> stream;

        public StreamNode(LogEntry logEntry, LinkedList<LogEntry> stream) {
            this.logEntry = logEntry;
            this.stream = stream;
        }

        @Override
        public int compareTo(StreamNode other) {
            return this.logEntry.getTimestamp()
                    .compareTo(other.logEntry.getTimestamp());
        }
    }

    /**
     * Merge all server logs.
     */
    public void mergeLogs() {

        LinkedList<LogEntry> server1 = logService.getLogs("server1");
        LinkedList<LogEntry> server2 = logService.getLogs("server2");
        LinkedList<LogEntry> server3 = logService.getLogs("server3");

        PriorityQueue<StreamNode> minHeap = new PriorityQueue<>();

        if (!server1.isEmpty()) {
            minHeap.offer(new StreamNode(server1.poll(), server1));
        }

        if (!server2.isEmpty()) {
            minHeap.offer(new StreamNode(server2.poll(), server2));
        }

        if (!server3.isEmpty()) {
            minHeap.offer(new StreamNode(server3.poll(), server3));
        }

        if (minHeap.isEmpty()) {

            System.out.println("\nNo Logs Found.\n");

            return;

        }

        System.out.println();
        System.out.println("======================================================");
        System.out.println("          DISTRIBUTED LOG AGGREGATOR");
        System.out.println("======================================================");

        int count = 1;

        while (!minHeap.isEmpty()) {

            StreamNode current = minHeap.poll();

            System.out.println(count++ + ".");
            System.out.println("--------------------------------------------");
            System.out.println("Time    : " + current.logEntry.getTimestamp());
            System.out.println("Server  : " + current.logEntry.getServerName());
            System.out.println("Message : " + current.logEntry.getMessage());
            System.out.println("--------------------------------------------");

            if (!current.stream.isEmpty()) {

                minHeap.offer(
                        new StreamNode(
                                current.stream.poll(),
                                current.stream
                        )
                );

            }

        }

        System.out.println("======================================================");
        System.out.println("Merge Completed Successfully");
        System.out.println("======================================================");
        System.out.println();

    }

}