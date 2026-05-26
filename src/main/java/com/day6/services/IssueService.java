package com.day6.services;

import java.util.ArrayList;
import java.util.List;

import com.day6.exceptions.EmptyTitleException;
import com.day6.exceptions.InvalidSeverityexception;
import com.day6.models.Bug;
import com.day6.models.Issue;
import com.day6.models.Task;

public class IssueService {

    // ✅ Store ONLY tasks
    private List<Task> taskList = new ArrayList<>();

    // ✅ Validation
    public void addIssue(Issue issue)
            throws EmptyTitleException, InvalidSeverityexception {

        // Title validation
        if (issue.getTitle() == null || issue.getTitle().trim().isEmpty()) {
            throw new EmptyTitleException("Title cannot be empty");
        }

        // Bug validation
        if (issue instanceof Bug) {

            String severity = ((Bug) issue).getSeverity();

            if (!(severity.equalsIgnoreCase("Low")
                    || severity.equalsIgnoreCase("Medium")
                    || severity.equalsIgnoreCase("High"))) {

                throw new InvalidSeverityexception("Invalid severity");
            }
        }

        System.out.println("Issue validation successful");
    }

    // ✅ Store tasks only
    public void addTask(Task task) {

        taskList.add(task);

        System.out.println("Task added successfully");
    }

    // ✅ View tasks
    public void viewTasks() {

        for (Task t : taskList) {

            System.out.println(
                    t.getTitle() + " | " +
                    t.getAssignedTo() + " | " +
                    t.getEstimatedHours()
            );
        }
    }

    // ✅ Check empty
    public boolean isEmpty() {

        return taskList.isEmpty();
    }
}