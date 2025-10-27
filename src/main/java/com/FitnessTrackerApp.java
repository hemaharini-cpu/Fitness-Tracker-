package com;

	import java.time.LocalDate;
	import java.util.Scanner;

	public class FitnessTrackerApp {

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        FitnessTracker tracker = new FitnessTracker();
	        int choice;

	        System.out.println("====================================");
	        System.out.println("🏋️ Welcome to the Fitness Tracker App!");
	        System.out.println("====================================");

	        do {
	            System.out.println("\n===== 🏃‍♀️ Fitness Tracker Menu =====");
	            System.out.println("1. Add Activity");
	            System.out.println("2. View All Activities");
	            System.out.println("3. Search Activities by Type");
	            System.out.println("4. View Total Calories Burned");
	            System.out.println("5. Sort Activities by Date");
	            System.out.println("6. Exit");
	            System.out.print("Enter your choice: ");

	            while (!sc.hasNextInt()) {
	                System.out.println("⚠️ Invalid input! Please enter a number.");
	                sc.next();
	            }

	            choice = sc.nextInt();
	            sc.nextLine(); // consume newline

	            switch (choice) {
	                case 1:
	                    try {
	                        System.out.print("Enter date (YYYY-MM-DD): ");
	                        LocalDate date = LocalDate.parse(sc.nextLine());

	                        System.out.println("Enter activity type (RUNNING, WALKING, CYCLING, YOGA, STRENGTH, SWIMMING, OTHER):");
	                        ActivityType type = ActivityType.valueOf(sc.nextLine().trim().toUpperCase());

	                        System.out.print("Enter duration (minutes): ");
	                        int duration = sc.nextInt();

	                        System.out.print("Enter calories burned: ");
	                        double calories = sc.nextDouble();
	                        sc.nextLine(); // consume newline

	                        System.out.print("Enter notes: ");
	                        String notes = sc.nextLine();

	                        tracker.addActivity(new Activity(date, type, duration, calories, notes));
	                    } catch (Exception e) {
	                        System.out.println("⚠️ Invalid input! Please try again.");
	                    }
	                    break;

	                case 2:
	                    tracker.viewActivities();
	                    break;

	                case 3:
	                    System.out.print("Enter activity type to search: ");
	                    try {
	                        ActivityType searchType = ActivityType.valueOf(sc.nextLine().trim().toUpperCase());
	                        tracker.searchByType(searchType);
	                    } catch (IllegalArgumentException e) {
	                        System.out.println("⚠️ Invalid type entered!");
	                    }
	                    break;

	                case 4:
	                    tracker.totalCalories();
	                    break;

	                case 5:
	                    tracker.sortByDate();
	                    break;

	                case 6:
	                    System.out.println("👋 Exiting... Stay fit and healthy!");
	                    break;

	                default:
	                    System.out.println("⚠️ Invalid choice! Try again.");
	            }

	        } while (choice != 6);

	        sc.close();
	    }
	}

}
