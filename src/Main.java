import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        BankAccount[] items = new BankAccount[3];

        items[0] = new BankAccount();
        items[0].setOwnerName("Sample A");
        items[0].setWithdrawalLimit(5000);

        items[1] = new BankAccount("Sample B", 10000, 5000);
        items[2] = new BankAccount("Sample C", 10000, 5000);

        System.out.println("Initial accounts:");
        printAll(items);

        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            printMenu();
            choice = readInt(scanner, "Select an option: ");

            switch (choice) {
                case 1:
                    printAll(items);
                    break;

                case 2: {
                    BankAccount selected = findById(items, scanner);
                    if (selected != null) {
                        double amount = readDouble(scanner, "Enter deposit amount: ");
                        if (selected.deposit(amount)) {
                            System.out.println("Accepted; state = " + selected.getBalance());
                        } else {
                            System.out.println("Rejected; unchanged");
                        }
                    }
                    break;
                }

                case 3: {
                    BankAccount selected = findById(items, scanner);
                    if (selected != null) {
                        double amount = readDouble(scanner, "Enter withdrawal amount: ");
                        if (selected.withdraw(amount)) {
                            System.out.println("Accepted; state = " + selected.getBalance());
                        } else {
                            System.out.println("Rejected; unchanged");
                        }
                    }
                    break;
                }

                case 4: {
                    BankAccount selected = findById(items, scanner);
                    if (selected != null) {
                        System.out.println("Current balance: " + selected.getBalance());
                    }
                    break;
                }

                case 5: {
                    BankAccount selected = findById(items, scanner);
                    if (selected != null) {
                        double previousLimit = selected.getWithdrawalLimit();
                        double newLimit = readDouble(scanner, "Enter new withdrawal limit: ");
                        selected.setWithdrawalLimit(newLimit);
                        if (selected.getWithdrawalLimit() == previousLimit && newLimit != previousLimit) {
                            System.out.println("Rejected; unchanged");
                        } else {
                            System.out.println("Updated; limit = " + selected.getWithdrawalLimit());
                        }
                    }
                    break;
                }

                case 0:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid option. Try again.");
                    break;
            }
        } while (choice != 0);

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n--- Bank Account Menu ---");
        System.out.println("1. Display all objects");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. Check balance");
        System.out.println("5. Change withdrawalLimit");
        System.out.println("0. Exit");
    }

    private static void printAll(BankAccount[] items) {
        for (int j = 0; j < items.length; j++) {
            System.out.println(items[j]);
        }
    }

    private static BankAccount findById(BankAccount[] items, Scanner scanner) {
        int searchId = readInt(scanner, "Enter account ID: ");
        BankAccount selected = null;

        for (BankAccount item : items) {
            if (item.getAccountId() == searchId) {
                selected = item;
                break;
            }
        }

        if (selected == null) {
            System.out.println("Object not found.");
        }
        return selected;
    }

    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextInt()) {
                int value = scanner.nextInt();
                scanner.nextLine();
                return value;
            }
            System.out.println("Invalid input. Please enter an integer.");
            scanner.nextLine();
        }
    }

    private static double readDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextDouble()) {
                double value = scanner.nextDouble();
                scanner.nextLine();
                return value;
            }
            System.out.println("Invalid input. Please enter a number.");
            scanner.nextLine();
        }
    }
}

