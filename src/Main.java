import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        BankAccount[] items = new BankAccount[3];
        items[0] = new BankAccount();
        items[0].setOwnerName("Sample A");
        items[0].setWithdrawalLimit(5000);
        items[1] = new BankAccount("Sample B", 10000, 5000);
        items[2] = new BankAccount("Sample C", 10000, 5000);

        for (int j = 0; j < items.length; j++) {
            System.out.println(items[j]);
        }

        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("1. Display all objects");
            System.out.println("2. deposit");
            System.out.println("3. withdraw");
            System.out.println("4. Check balance");
            System.out.println("5. Change withdrawalLimit");
            System.out.println("0. Exit");

            while (!scanner.hasNextInt()) {
                System.out.println("Invalid input.");
                scanner.nextLine();
            }
            choice = scanner.nextInt();
            scanner.nextLine();

            if (choice >= 2 && choice <= 5) {
                System.out.print("Enter account ID: ");

                while (!scanner.hasNextInt()) {
                    System.out.println("Invalid input.");
                    scanner.nextLine();
                }
                int searchId = scanner.nextInt();
                scanner.nextLine();

                BankAccount selected = null;
                for (BankAccount item : items) {
                    if (item.getAccountId() == searchId) {
                        selected = item;
                        break;
                    }
                }
                if (selected == null) {
                    System.out.println("Object not found.");
                    continue;
                }

                switch (choice) {
                    case 2:
                        System.out.print("Enter deposit amount: ");
                        while (!scanner.hasNextDouble()) {
                            System.out.println("Invalid input.");
                            scanner.nextLine();
                        }
                        double depAmount = scanner.nextDouble();
                        scanner.nextLine();
                        if (selected.deposit(depAmount)) {
                            System.out.println("Accepted; state = " + selected.getBalance());
                        } else {
                            System.out.println("Rejected; unchanged");
                        }
                        break;

                    case 3:
                        System.out.print("Enter withdrawal amount: ");
                        while (!scanner.hasNextDouble()) {
                            System.out.println("Invalid input.");
                            scanner.nextLine();
                        }
                        double witAmount = scanner.nextDouble();
                        scanner.nextLine();
                        if (selected.withdraw(witAmount)) {
                            System.out.println("Accepted; state = " + selected.getBalance());
                        } else {
                            System.out.println("Rejected; unchanged");
                        }
                        break;

                    case 4:
                        System.out.println(selected.getBalance());
                        break;

                    case 5:
                        System.out.print("Enter new withdrawal limit: ");

                        while (!scanner.hasNextDouble()) {
                            System.out.println("Invalid input.");
                            scanner.nextLine();
                        }

                        double newLimit = scanner.nextDouble();
                        scanner.nextLine();

                        double oldLimit = selected.getWithdrawalLimit();

                        selected.setWithdrawalLimit(newLimit);

                        if (newLimit > 0 && Double.isFinite(newLimit)) {
                            System.out.println(
                                    "Accepted; limit = " + selected.getWithdrawalLimit()
                            );
                        } else {
                            System.out.println(
                                    "Rejected; limit unchanged = " + oldLimit
                            );
                        }
                        break;
                }
            } else if (choice == 1) {
                for (int j = 0; j < items.length; j++) {
                    System.out.println(items[j]);
                }
            }
        } while (choice != 0);

        scanner.close();
    }
}