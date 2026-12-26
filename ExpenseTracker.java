import java.util.Scanner;

public class ExpenseTracker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double budget = 0;
        double[] amount = new double[10];
        String[] expenseName = new String[10];
        String[] category = new String[10];

        int count = 0;
        int choice;

        System.out.println("================================");
        System.out.println("        EXPENSE TRACKER");
        System.out.println("================================");

        while (true) {

            System.out.println("\n1. Set Budget");
            System.out.println("2. Add Expense");
            System.out.println("3. View Expenses");
            System.out.println("4. Total Expenses");
            System.out.println("5. Remaining Budget");
            System.out.println("6. Delete Expense");
            System.out.println("7. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            // Set Budget
            if (choice == 1) {

                System.out.print("Enter your budget: ");
                budget = sc.nextDouble();

                System.out.println("Budget set successfully!");
                System.out.println("Budget: Rs. " + budget);
            }

            // Add Expense
            else if (choice == 2) {

                if (count < 10) {

                    System.out.print("Enter expense name: ");
                    expenseName[count] = sc.nextLine();

                    System.out.print("Enter amount: ");
                    amount[count] = sc.nextDouble();
                    sc.nextLine();

                    System.out.print("Enter category: ");
                    category[count] = sc.nextLine();

                    count++;

                    System.out.println("Expense added successfully!");

                } else {

                    System.out.println("Expense limit reached!");
                }
            }

            // View Expenses
            else if (choice == 3) {

                if (count == 0) {

                    System.out.println("No expenses added yet.");

                } else {

                    System.out.println("\n----------- EXPENSES -----------");

                    for (int i = 0; i < count; i++) {

                        System.out.println(
                            (i + 1) + ". " +
                            expenseName[i] +
                            " | Rs. " +
                            amount[i] +
                            " | " +
                            category[i]
                        );
                    }

                    System.out.println("--------------------------------");
                }
            }

            // Total Expenses
            else if (choice == 4) {

                double total = 0;

                for (int i = 0; i < count; i++) {
                    total = total + amount[i];
                }

                System.out.println("Total Expenses: Rs. " + total);
            }

            // Remaining Budget
            else if (choice == 5) {

                double total = 0;

                for (int i = 0; i < count; i++) {
                    total = total + amount[i];
                }

                double remaining = budget - total;

                System.out.println("Budget: Rs. " + budget);
                System.out.println("Total Expenses: Rs. " + total);
                System.out.println("Remaining Budget: Rs. " + remaining);
            }

            // Delete Expense
            else if (choice == 6) {

                if (count == 0) {

                    System.out.println("No expenses to delete.");

                } else {

                    System.out.println("\n----------- EXPENSES -----------");

                    for (int i = 0; i < count; i++) {

                        System.out.println(
                            (i + 1) + ". " +
                            expenseName[i] +
                            " | Rs. " +
                            amount[i] +
                            " | " +
                            category[i]
                        );
                    }

                    System.out.print("Enter expense number to delete: ");
                    int delete = sc.nextInt();

                    if (delete >= 1 && delete <= count) {

                        int index = delete - 1;

                        for (int i = index; i < count - 1; i++) {

                            expenseName[i] = expenseName[i + 1];
                            amount[i] = amount[i + 1];
                            category[i] = category[i + 1];
                        }

                        count--;

                        System.out.println("Expense deleted successfully!");

                    } else {

                        System.out.println("Invalid expense number!");
                    }
                }
            }

            // Exit
            else if (choice == 7) {

                System.out.println("Thank you for using Expense Tracker!");
                break;
            }

            // Invalid Choice
            else {

                System.out.println("Invalid choice!");
            }
        }

        sc.close();
    }
}
