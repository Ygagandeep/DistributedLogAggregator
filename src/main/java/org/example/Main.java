package org.example;

import org.example.service.LogAggregator;
import org.example.service.LogService;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        LogService logService = new LogService();
        LogAggregator logAggregator = new LogAggregator();

        while (true) {

            System.out.println("\n=========================================");
            System.out.println("     DISTRIBUTED LOG AGGREGATOR");
            System.out.println("=========================================");
            System.out.println("1. Add Log Entry");
            System.out.println("2. Display Merged Logs");
            System.out.println("3. Exit");
            System.out.println("=========================================");

            System.out.print("Enter Choice : ");

            int choice;

            try {

                choice = Integer.parseInt(scanner.nextLine());

            } catch (NumberFormatException e) {

                System.out.println("Invalid Choice.");
                continue;

            }

            switch (choice) {

                case 1 -> {

                    String serverName;

                    System.out.println("\nSelect Server");
                    System.out.println("1. Server1");
                    System.out.println("2. Server2");
                    System.out.println("3. Server3");

                    System.out.print("Choice : ");

                    int server;

                    try {

                        server = Integer.parseInt(scanner.nextLine());

                    } catch (NumberFormatException e) {

                        System.out.println("Invalid Choice.");
                        continue;

                    }

                    switch (server) {

                        case 1 -> serverName = "server1";

                        case 2 -> serverName = "server2";

                        case 3 -> serverName = "server3";

                        default -> {

                            System.out.println("Invalid Server.");
                            continue;

                        }

                    }

                    System.out.print("Enter Time (HH:mm:ss) : ");
                    String time = scanner.nextLine();

                    System.out.print("Enter Message : ");
                    String message = scanner.nextLine();

                    logService.addLog(serverName, time, message);

                }

                case 2 -> {

                    logAggregator.mergeLogs();

                }

                case 3 -> {

                    System.out.println("\nThank You!");
                    scanner.close();
                    return;

                }

                default -> System.out.println("Invalid Choice.");

            }

        }

    }

}