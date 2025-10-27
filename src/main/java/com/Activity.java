package com;

import java.io.Serializable;
import java.time.LocalDate;
public class  Activity implements Serializable{
	private static  final long serailVersionUID=1L;

	private static  int idCounter=1;
	
	private LocalDate date;
	private ActivityType type;
	private int durationMinutes;
	private double caloriesBurned;
	private String notes;
	public Activity(LocalDate date, ActivityType type, int durationMinutes, double caloriesBurned, String notes) {
		super();
		this.date = date;
		this.type = type;
		this.durationMinutes = durationMinutes;
		this.caloriesBurned = caloriesBurned;
		this.notes = notes;
	}
	public static int getIdCounter() {
		return idCounter;
	}
	public static void setIdCounter(int idCounter) {
		Activity.idCounter = idCounter;
	}
	public LocalDate getDate() {
		return date;
	}
	public void setDate(LocalDate date) {
		this.date = date;
	}
	public ActivityType getType() {
		return type;
	}
	public void setType(ActivityType type) {
		this.type = type;
	}
	public int getDurationMinutes() {
		return durationMinutes;
	}
	public void setDurationMinutes(int durationMinutes) {
		this.durationMinutes = durationMinutes;
	}
	public double getCaloriesBurned() {
		return caloriesBurned;
	}
	public void setCaloriesBurned(double caloriesBurned) {
		this.caloriesBurned = caloriesBurned;
	}
	public String getNotes() {
		return notes;
	}
	public void setNotes(String notes) {
		this.notes = notes;
	}
	@Override
	public String toString() {
		return "Activity [date=" + date + ", type=" + type + ", durationMinutes=" + durationMinutes
				+ ", caloriesBurned=" + caloriesBurned + ", notes=" + notes + "]";
	}
	
	
}
	