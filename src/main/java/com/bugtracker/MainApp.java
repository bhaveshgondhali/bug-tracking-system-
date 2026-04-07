package com.bugtracker;

import com.bugtracker.entity.Bug;
import com.bugtracker.entity.User;
import com.bugtracker.service.AuthService;
import com.bugtracker.service.BugService;
import com.bugtracker.dao.BugDAO;
import com.bugtracker.dao.UserDAO;

import java.util.List;
import java.util.Scanner;

public class MainApp {

    static Scanner sc = new Scanner(System.in);
    static AuthService authService = new AuthService();
    static BugService bugService = new BugService();
    static BugDAO bugDAO = new BugDAO();
    static UserDAO userDAO = new UserDAO();

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n1. Login\n2. Exit");
            int choice = sc.nextInt();

            if (choice == 1) {
                login();
            } else {
                break;
            }
        }
    }

    private static void login() {
        System.out.print("Username: ");
        String user = sc.next();
        System.out.print("Password: ");
        String pass = sc.next();

        User u = authService.login(user, pass);

        if (u == null) {
            System.out.println("Invalid login!");
            return;
        }

        if (u.getRole().equalsIgnoreCase("ADMIN")) {
            adminMenu(u);
        } else {
            devMenu(u);
        }
    }

    // ================= ADMIN MENU =================
    private static void adminMenu(User admin) {
        while (true) {
            System.out.println("\n--- Admin Menu ---");
            System.out.println("1. Create Bug");
            System.out.println("2. Assign Bug");
            System.out.println("3. View All Bugs");
            System.out.println("4. Update Bug Status");
            System.out.println("5. Logout");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    createBug();
                    break;

                case 2:
                    assignBug();
                    break;

                case 3:
                    viewAllBugs();
                    break;

                case 4:
                    updateBugStatus();
                    break;

                case 5:
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    // ================= DEV MENU =================
    private static void devMenu(User dev) {
        while (true) {
            System.out.println("\n--- Developer Menu ---");
            System.out.println("1. View My Bugs");
            System.out.println("2. Update Bug Status");
            System.out.println("3. Logout");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    viewMyBugs(dev);
                    break;

                case 2:
                    updateBugStatus();
                    break;

                case 3:
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    // ================= FEATURES =================

    private static void createBug() {
        sc.nextLine(); // clear buffer

        System.out.print("Title: ");
        String title = sc.nextLine();

        System.out.print("Description: ");
        String desc = sc.nextLine();

        System.out.print("Priority (LOW/MEDIUM/HIGH): ");
        String priority = sc.nextLine();

        bugService.createBug(title, desc, priority);

        System.out.println("Bug created successfully!");
    }

    private static void assignBug() {
        viewAllBugs();

        System.out.print("Enter Bug ID to assign: ");
        int bugId = sc.nextInt();

        System.out.print("Enter Developer ID: ");
        int devId = sc.nextInt();

        Bug bug = findBugById(bugId);
        User dev = findUserById(devId);

        if (bug == null || dev == null) {
            System.out.println("Invalid Bug or User!");
            return;
        }

        bugService.assignBug(bug, dev);

        System.out.println("Bug assigned successfully!");
    }

    private static void viewAllBugs() {
        List<Bug> bugs = bugDAO.getAllBugs();

        System.out.println("\n--- Bug List ---");
        for (Bug b : bugs) {
            System.out.println("ID: " + b.getId()
                    + " | Title: " + b.getTitle()
                    + " | Status: " + b.getStatus()
                    + " | Priority: " + b.getPriority());
        }
    }

    private static void viewMyBugs(User dev) {
        List<Bug> bugs = bugDAO.getBugsByUser(dev.getId());

        System.out.println("\n--- My Bugs ---");
        for (Bug b : bugs) {
            System.out.println("ID: " + b.getId()
                    + " | Title: " + b.getTitle()
                    + " | Status: " + b.getStatus());
        }
    }

    private static void updateBugStatus() {
        viewAllBugs();

        System.out.print("Enter Bug ID: ");
        int bugId = sc.nextInt();

        Bug bug = findBugById(bugId);

        if (bug == null) {
            System.out.println("Bug not found!");
            return;
        }

        System.out.println("Enter Status:");
        System.out.println("1. ASSIGNED");
        System.out.println("2. IN_PROGRESS");
        System.out.println("3. RESOLVED");
        System.out.println("4. CLOSED");

        int choice = sc.nextInt();

        String status = switch (choice) {
            case 1 -> "ASSIGNED";
            case 2 -> "IN_PROGRESS";
            case 3 -> "RESOLVED";
            case 4 -> "CLOSED";
            default -> null;
        };

        if (status == null) {
            System.out.println("Invalid choice!");
            return;
        }

        bugService.updateStatus(bug, status);

        System.out.println("Status updated!");
    }

    // ================= HELPERS =================

    private static Bug findBugById(int id) {
        return bugDAO.getAllBugs()
                .stream()
                .filter(b -> b.getId() == id)
                .findFirst()
                .orElse(null);
    }

    private static User findUserById(int id) {
        return userDAO.getAllUsers()
                .stream()
                .filter(u -> u.getId() == id)
                .findFirst()
                .orElse(null);
    }
}