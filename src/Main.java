import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        AccountDAO dao = new AccountDAO();

        while (true) {
            System.out.println("\n=== FinVault CLI ===");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transfer");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();

            try {
                switch (choice) {

                    case 1 -> {
                        System.out.print("Enter account ID: ");
                        int accId = sc.nextInt();
                        double balance = dao.getBalance(accId);
                        System.out.println("Balance: " + balance);
                    }

                    case 2 -> {
                        System.out.print("Enter account ID: ");
                        int accId = sc.nextInt();
                        System.out.print("Enter amount: ");
                        double amount = sc.nextDouble();
                        dao.deposit(accId, amount);
                        System.out.println("Deposit successful");
                    }

                    case 3 -> {
                        System.out.print("Enter account ID: ");
                        int accId = sc.nextInt();
                        System.out.print("Enter amount: ");
                        double amount = sc.nextDouble();
                        dao.withdraw(accId, amount);
                        System.out.println("Withdrawal successful");
                    }

                    case 4 -> {
                        System.out.print("From account ID: ");
                        int from = sc.nextInt();
                        System.out.print("To account ID: ");
                        int to = sc.nextInt();
                        System.out.print("Enter amount: ");
                        double amount = sc.nextDouble();
                        dao.transfer(from, to, amount);
                        System.out.println("Transfer successful");
                    }

                    case 5 -> {
                        System.out.println("Exiting FinVault.");
                        sc.close();
                        return;
                    }

                    default -> System.out.println("Invalid choice");
                }

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
