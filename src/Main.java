import java.util.Scanner;
abstract class Tracker {
    abstract void displayMenu();
}
class Expense {
    private String category;
    private double amount;
    private String date;
    public Expense(String date, String category, double amount) {
        this.date = date;
        this.category = category;
        this.amount = amount;
    }
    public String getCategory() {
        return category;
    }
    public double getAmount() {
        return amount;
    }
    public void display() {
        System.out.println("Date: " + date + " | Category: " + category + " | Amount: " + amount);
    }
}
class ExpenseTracker extends Tracker {
    private Expense[] expenses = new Expense[100];
    private int count = 0;
    private double monthlyBudget;
    private Scanner sc = new Scanner(System.in);

    public void setBudget() {
        System.out.print("Enter monthly budget: ");
        monthlyBudget = sc.nextDouble();
        System.out.println("Budget set to " + monthlyBudget);
    }
    public void addExpense() {
        if (count >= 100) {
            System.out.println("Expense limit reached!");
            return;
        }
        System.out.print("Enter date (DD/MM/YYYY): ");
        String date = sc.next();
        System.out.print("Enter category: ");
        String category = sc.next();
        System.out.print("Enter amount: ");
        double amount = sc.nextDouble();
        expenses[count++] = new Expense(date, category, amount);
        System.out.println("Expense added successfully!");
    }
    public void viewExpenses() {
        double total = 0;
        System.out.println("\n--- All Expenses ---");
        for (int i = 0; i < count; i++) {
            expenses[i].display();
            total += expenses[i].getAmount();
        }
        System.out.println("Total Spent: " + total);
        if (total > monthlyBudget) {
            System.out.println("Budget Exceeded!");
        } else if (total >= 0.9 * monthlyBudget) {
            System.out.println("Warning: Near budget limit!");
        }
    }

    public void categoryWiseTotal() {
        System.out.print("Enter category: ");
        String cat = sc.next();
        double sum = 0;
        for (int i = 0; i < count; i++) {
            if (expenses[i].getCategory().equalsIgnoreCase(cat)) {
                sum += expenses[i].getAmount();
            }
        }
        System.out.println("Total spent on " + cat + ": " + sum);
    }
    @Override
    void displayMenu() {
        int choice;
        do {
            System.out.println("\n===== Expense Tracker Menu =====");
            System.out.println("1. Add Expense");
            System.out.println("2. View Expenses");
            System.out.println("3. Category Wise Total");
            System.out.println("4. Change Budget");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            switch (choice) {
                case 1 -> addExpense();
                case 2 -> viewExpenses();
                case 3 -> categoryWiseTotal();
                case 4 -> setBudget();
                case 0 -> System.out.println("Goodbye!");
                default -> System.out.println("Invalid choice!");
            }
        } while (choice != 0);
    }
}
public class Main {
    public static void main(String[] args) {
        System.out.println("=== Welcome to Personal Expense Tracker ===");
        ExpenseTracker tracker = new ExpenseTracker();
        tracker.setBudget();
        tracker.displayMenu();
    }
}
