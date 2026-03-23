package com.mycompany.Streaming02;

import java.util.ArrayList;
import java.util.Scanner;

class Series {

    private ArrayList<SeriesModel> seriesList = new ArrayList<>();
    private Scanner input = new Scanner(System.in);

    // Capture Series
    public String captureSeries() {
        System.out.println("\nEnter series details:");

        System.out.print("Enter the series id: ");
        String id = input.nextLine();

        System.out.print("Enter the series name: ");
        String name = input.nextLine();

        System.out.print("Enter the series age restriction: ");
        String age = input.nextLine();

        System.out.print("Enter number of episodes: ");
        String episodes = input.nextLine();

        if (age.matches("\\d+")) {
            int ageNum = Integer.parseInt(age);
            if (ageNum < 2 || ageNum > 18) {
                return "Age must be between 2 and 18.";
            }
        }

        // Add the new series to the list
        seriesList.add(new SeriesModel(id, name, age, episodes));

        return "Series processed successfully!!!";
    }

    // Search Series
    public String searchSeries() {
        System.out.print("\nEnter series id to search: ");
        String searchId = input.nextLine();

        for (SeriesModel s : seriesList) {
            if (s.SeriesId.equals(searchId)) {
                return "Series Found: " + s.toString();
            }
        }

        return "No series data could be found.";
    }

    // Update Series
    public String updateSeries() {
        System.out.print("\nEnter the series id to update: ");
        String id = input.nextLine();

        for (SeriesModel s : seriesList) {
            if (s.SeriesId.equals(id)) {

                System.out.print("Enter new age restriction: ");
                String newAge = input.nextLine();

                if (!newAge.matches("\\d+")) {
                    return "Invalid input!";
                }

                int ageNum = Integer.parseInt(newAge);
                if (ageNum < 2 || ageNum > 18) {
                    return "Age must be between 2 and 18.";
                }

                s.SeriesAge = newAge;
                return "Series updated successfully.";
            }
        }
        return "Series not found.";
    }

    // Delete Series
    public String deleteSeries() {
        System.out.print("\nEnter the series id to delete: ");
        String id = input.nextLine();

        for (SeriesModel s : seriesList) {
            if (s.SeriesId.equals(id)) {
                seriesList.remove(s);
                return "Series deleted successfully.";
            }
        }
        return "Series not found.";
    }

    // Report
    public String seriesReport() {
        if (seriesList.isEmpty()) {
            return "No series available.";
        }

        StringBuilder report = new StringBuilder();
        report.append("\n--- SERIES REPORT - 2025 ---\n");

        for (SeriesModel s : seriesList) {
            report.append("----------------------------\n")
                  .append(s.toString()).append("\n");
        }
        return report.toString();
    }
}