import java.util.ArrayList;
import java.util.Scanner;

class Expense {
    String description;
    double amount;

    Expense(String description, double amount) {
        this.description = description;
        this.amount = amount;
    }
}

public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        ArrayList<Expense> expenses = new ArrayList<>();

        while (true) {

            System.out.println("\t\tExpense Tracker Menu:");
            System.out.println("\t\t1. Add Expense");
            System.out.println("\t\t2. View Expenses");
            System.out.println("\t\t3. Delete Expense");
            System.out.println("\t\t4. Exit");
            System.out.print("\t\tEnter your choice: ");

            int choice;
            if (sc.hasNextInt()) {
                choice = sc.nextInt();
            } else {
                sc.next();
                System.out.println("Invalid choice.");
                continue;
            }
            System.out.println();

            switch (choice) {
                case 1:
                    addExpense(expenses);
                    break;

                case 2:
                    System.out.println("----------------------------------------------------------------------");
                    viewExpenses(expenses);
                    break;

                case 3:
                    System.out.println("----------------------------------------------------------------------");
                    deleteExpense(expenses);
                    break;

                case 4:
                    System.out.println("----------------------------------------------------------------------");
                    System.out.println("\t\tExiting the program.");
                    return;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    public static void addExpense(ArrayList<Expense> expenses) {
        sc.nextLine();

        System.out.print("\t\tEnter description: ");
        String desc = sc.nextLine();

        System.out.print("\t\tEnter amount: ");
        double amount;

        while (true) {
            if (sc.hasNextDouble()) {
                amount = sc.nextDouble();
                break;
            } else {
                System.out.print("Invalid amount. Enter again: ");
                sc.next();
            }
        }

        expenses.add(new Expense(desc, amount));
        System.out.println("\t\tExpense added successfully.");
        System.out.println("----------------------------------------------------------------------");
    }

    public static void viewExpenses(ArrayList<Expense> expenses) {

        if (expenses.isEmpty()) {
            System.out.println("\t\tNo expenses to show.");
            return;
        }

        System.out.println();
        System.out.printf("\t\t%-20s %s\n", "Description", "Amount");
        System.out.println("\t\t-----------------------------------");

        double total = 0;

        for (Expense e : expenses) {
            System.out.printf("\t\t%-20s %.0f\n", e.description, e.amount);
            total += e.amount;
        }

        System.out.println("\t\t-----------------------------------");
        System.out.printf("\t\t%-20s %.0f\n\n", "Total Expense", total);
    }

    public static void deleteExpense(ArrayList<Expense> expenses) {
        if (expenses.isEmpty()) {
            System.out.println("\t\tNo expenses to delete.");
            return;
        }

        System.out.print("\t\tEnter the index of the expense to delete (starting from 1): ");

        int index;
        while (true) {
            if (sc.hasNextInt()) {
                index = sc.nextInt();
                break;
            } else {
                System.out.print("Invalid index. Enter again: ");
                sc.next();
            }
        }

        if (index < 1 || index > expenses.size()) {
            System.out.println("\t\tInvalid index. Please try again.");
            return;
        }

        expenses.remove(index - 1);
        System.out.println("\t\tExpense deleted successfully.");
    }
}