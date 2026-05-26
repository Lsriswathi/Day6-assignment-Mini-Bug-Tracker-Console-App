package com.day6.models;

public abstract class Issue {
    private String title;
    private String assignedTo;

    public Issue(String title, String assignedTo) {
        this.title = title;
        this.assignedTo = assignedTo;
    }

    public String getTitle() {
        return title;
    }

    public String getAssignedTo() {
        return assignedTo;
    }

    public abstract String getType();

    public abstract void displayDetails();


}
