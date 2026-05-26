package com.day6.models;

public class Task extends Issue {
     private int estimatedHours;

    public Task(String title, String assignedTo, int estimatedHours) {
        super(title, assignedTo);
        this.estimatedHours = estimatedHours;
    }

    public int getEstimatedHours() {
        return estimatedHours;
    }

    @Override
    public String getType() {
        return "Task";
    }

    @Override
    public void displayDetails() {
        System.out.println("Title: " + getTitle());
        System.out.println("Assigned To: " + getAssignedTo());
        System.out.println("Estimated Hours: " + estimatedHours);
    }

}
