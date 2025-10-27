package com;

import java.io.*;
import java.time.LocalDate;
import java.util.*;

public class FitnessTracker {

    private List<Activity> activities;
    private static final String FILE_NAME = "activities.dat"; // file for saving data

    public FitnessTracker() {
        activities = loadActivities();
    }

    // Add new activity
    public void addActivity(Activity activity) {
        activities.add(activity);
        saveActivities();
        System.out.println("✅ Activity added and saved successfully!");
    }

    // View all activities
    public void viewActivities() {
        if (activities.isEmpty()) {
            System.out.println("⚠️ No activities found!");
            return;
        }
        System.out.println("\n📋 List of Activities:");
        for (Activity a : activities) {
            System.out.println(a);
        }
    }

    // Search by type
    public void searchByType(ActivityType type) {
        boolean found = false;
        System.out.println("\n🔍 Activities of type: " + type);
        for (Activity a : activities) {
            if (a.getType() == type) {
                System.out.println(a);
                found = true;
            }
        }
        if (!found) System.out.println("⚠️ No activity found for type: " + type);
    }

    // Total calories
    public void totalCalories() {
        double total = 0;
        for (Activity a : activities) total += a.getCaloriesBurned();
        System.out.println("\n🔥 Total Calories Burned: " + total);
    }

    // Save activities to file
    private void saveActivities() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(activities);
        } catch (IOException e) {
            System.out.println("⚠️ Error saving activities: " + e.getMessage());
        }
    }

    // Load activities from file
    @SuppressWarnings("unchecked")
    private List<Activity> loadActivities() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return new ArrayList<>();

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            return (List<Activity>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("⚠️ Error loading activities: " + e.getMessage());
            return new ArrayList<>();
        }
    }

 // Add this method inside FitnessTracker.java
    public void sortByDate() {
        activities.sort(Comparator.comparing(Activity::getDate));
        System.out.println("\n📅 Activities sorted by date:");
        viewActivities();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        FitnessTracker tracker = new FitnessTracker();
        int choice;

        do {
            System.out.println("\n===== 🏃‍♀️ Fitness Tracker Menu =====");
            System.out.println("1. Add Activity");
            System.out.println("2. View Activities");
            System.out.println("3. Search Activity by Type");
            System.out.println("4. View Total Calories Burned");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter date (YYYY-MM-DD): ");
                    LocalDate date = LocalDate.parse(sc.nextLine());

                    System.out.println("Enter activity type (RUNNING, WALKING, CYCLING, YOGA, STRENGTH, SWIMMING, OTHER):");
                    ActivityType type = ActivityType.valueOf(sc.nextLine().toUpperCase());

                    System.out.print("Enter duration (minutes): ");
                    int duration = sc.nextInt();
                    System.out.print("Enter calories burned: ");
                    double calories = sc.nextDouble();
                    sc.nextLine();
                    System.out.print("Enter notes: ");
                    String notes = sc.nextLine();

                    tracker.addActivity(new Activity(date, type, duration, calories, notes));
                    break;

                case 2:
                    tracker.viewActivities();
                    break;

                case 3:
                    System.out.print("Enter activity type to search: ");
                    ActivityType searchType = ActivityType.valueOf(sc.nextLine().toUpperCase());
                    tracker.searchByType(searchType);
                    break;

                case 4:
                    tracker.totalCalories();
                    break;

                case 5:
                    System.out.println("👋 Exiting... Stay fit and healthy!");
                    break;

                default:
                    System.out.println("⚠️ Invalid choice! Try again.");
            }

        } while (choice != 5);
        sc.close();
    }
}
