package com.scheduler.main;

import com.scheduler.service.EventManager;
import java.util.Scanner;

public class EventSchedulerApp {

    public static void main(String[] args) {

        EventManager manager = new EventManager();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Event Scheduler ===");
            System.out.println("1. Add Event");
            System.out.println("2. View All Events");
            System.out.println("3. View Upcoming Events");
            System.out.println("4. View Overdue Events");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Title: ");
                    String title = scanner.nextLine();

                    System.out.print("Description: ");
                    String description = scanner.nextLine();

                    System.out.print("Year: ");
                    int year = scanner.nextInt();

                    System.out.print("Month (1-12): ");
                    int month = scanner.nextInt();

                    System.out.print("Day: ");
                    int day = scanner.nextInt();

                    System.out.print("Hour (0-23): ");
                    int hour = scanner.nextInt();

                    System.out.print("Minute: ");
                    int minute = scanner.nextInt();

                    manager.addEvent(title, description, year, month, day, hour, minute);
                    System.out.println("Event added successfully!");
                    break;

                case 2:
                    manager.viewAllEvents();
                    break;

                case 3:
                    manager.viewUpcomingEvents();
                    break;

                case 4:
                    manager.viewOverdueEvents();
                    break;

                case 5:
                    System.out.println("Exiting Event Scheduler...");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
