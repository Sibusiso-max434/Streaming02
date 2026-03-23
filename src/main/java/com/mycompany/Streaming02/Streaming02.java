package com.mycompany.Streaming02;

import java.util.Scanner;

public class Streaming02 {

    public static void main(String[] args) {


        Scanner input = new Scanner(System.in);
        Series seriesApp = new Series(); // Correct class name "Series"

        // Start screen
        System.out.println("LATEST SERIES - 2025");
        System.out.println("************************");
        System.out.print("Enter (1) to launch menu or any other key to exit: ");
        String start = input.nextLine();

        if (!start.equals("1")) {
            System.out.println("Goodbye!");
            return;
        }

        // Main menu loop
        while (true) {
            System.out.println("\nPlease select one of the following menu items:");
            System.out.println("(1) Capture a new series");
            System.out.println("(2) Search for a series");
            System.out.println("(3) Update series age restriction");
            System.out.println("(4) Delete a series");
            System.out.println("(5) Print series report - 2025");
            System.out.println("(6) Exit application");

            String choice = input.nextLine();

            switch (choice) {
                case "1":
                    seriesApp.captureSeries();
                    break;
                case "2":
                    seriesApp.searchSeries();
                    break;
                case "3":
                    seriesApp.updateSeries();
                    break;
                case "4":
                    seriesApp.deleteSeries();
                    break;
                case "5":
                    seriesApp.seriesReport();
                    break;
                case "6":
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }
}
        
 
