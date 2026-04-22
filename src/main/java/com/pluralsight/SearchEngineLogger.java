package com.pluralsight;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        try {
            FileWriter writer = new FileWriter("logs.txt", true); // append = true

            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            String timestamp = LocalDateTime.now().format(formatter);

            writer.write(timestamp + " " + action + "\n");
            writer.close();

        } catch (IOException e) {
            System.out.println("Error writing to file.");
        }
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Log launch
        logAction("launch");

        while (true) {
            System.out.print("Enter a search term (X to exit): ");
            String input = scanner.nextLine();

            if (input.equalsIgnoreCase("X")) {
                logAction("exit");
                System.out.println("Exiting application...");
                break;
            }

            // Log search
            logAction("search : " + input);
        }

        scanner.close();
    }
}