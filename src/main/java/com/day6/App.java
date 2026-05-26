package com.day6;

import java.io.FileWriter;
import java.util.Scanner;

import com.day6.dao.BugDAO;
import com.day6.models.Bug;
import com.day6.models.Task;
import com.day6.services.IssueService;


public class App {

    public static void log(Exception e) {
        try (FileWriter fw = new FileWriter("error.log", true)) {
            fw.write(e.getMessage() + "\n");
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        IssueService issueService = new IssueService();
        //IssueService taskService = new IssueService();
        BugDAO bugDAO = new BugDAO();

        while (true) {

            System.out.println("\n==============================");
            System.out.println("      BUG TRACKER MENU");
            System.out.println("==============================");

            System.out.println("1. Add Bug");
            System.out.println("2. Add Task");
            System.out.println("3. View All Issues");
            System.out.println("4. Update Bug Status");
            System.out.println("5. Delete Bug");
            System.out.println("6. Exit");

            System.out.print("\n👉 Enter your choice: ");

            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("❌ Invalid choice! Enter number 1-6");
                continue;
            }

            try {

                switch (choice) {

                    // ================= ADD BUG =================
                    case 1:

                        System.out.print("Title: ");
                        String bt = sc.nextLine();

                        System.out.print("Assigned To: ");
                        String ba = sc.nextLine();

                        System.out.print("Severity (Low/Medium/High): ");
                        String bs = sc.nextLine();

                        Bug bug = new Bug(bt, ba, bs);

                        issueService.addIssue(bug); // validation only
                        bugDAO.insertBug(bug);      // DB insert

                        break;

                    // ================= ADD TASK =================
                    case 2:

                        System.out.print("Title: ");
                        String tt = sc.nextLine();

                        System.out.print("Assigned To: ");
                        String ta = sc.nextLine();

                        System.out.print("Hours: ");
                        int th = Integer.parseInt(sc.nextLine());

                        Task task = new Task(tt, ta, th);

                        issueService.addIssue(task);
                        issueService.addTask(task); // memory only

                        break;

                    // ================= VIEW ALL =================
                    case 3:

                        System.out.println("\n====== BUGS (DB) ======");
                        bugDAO.getAllBugs();

                        System.out.println("\n====== TASKS (MEMORY) ======");

                        if (issueService.isEmpty()) {
                            System.out.println("No tasks assigned");
                        } else {
                            issueService.viewTasks();
                        }

                        break;

                    // ================= UPDATE STATUS =================
                    case 4:

                        System.out.print("Bug ID: ");
                        int id = Integer.parseInt(sc.nextLine());

                        System.out.print("Status (OPEN/IN_PROGRESS/RESOLVED): ");
                        String st = sc.nextLine();

                        bugDAO.updateStatus(id, st);

                        break;

                    // ================= DELETE BUG =================
                    case 5:

                        System.out.print("Bug ID: ");
                        int did = Integer.parseInt(sc.nextLine());

                        bugDAO.deleteBug(did);

                        break;

                    // ================= EXIT =================
                    case 6:

                        System.out.println("Exiting...");
                        return;

                    default:
                        System.out.println("❌ Invalid choice");
                }

            } catch (Exception e) {
                System.out.println("❌ Error: " + e.getMessage());
                log(e);
            }
        }
    }
}