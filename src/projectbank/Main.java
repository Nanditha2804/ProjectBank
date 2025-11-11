package projectbank;


import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Bank bank = new Bank();

        while (true) {
            System.out.println("\n===== BANKING SYSTEM SIMULATOR =====");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transfer Funds");
            System.out.println("5. Show Balance");
            System.out.println("6. Show All Accounts");
            System.out.println("7. Simulate Multithreading");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");

            try {
                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                        System.out.print("Enter your name: ");
                        String name = sc.nextLine();
                        bank.createAccount(name);
                        break;

                    case 2:
                        System.out.print("Enter Account Number: ");
                        String accNum = sc.nextLine();
                        System.out.print("Enter Deposit Amount: ");
                        double depAmt = sc.nextDouble();
                        bank.getAccount(accNum).deposit(depAmt);
                        break;

                    case 3:
                        System.out.print("Enter Account Number: ");
                        accNum = sc.nextLine();
                        System.out.print("Enter Withdrawal Amount: ");
                        double withAmt = sc.nextDouble();
                        bank.getAccount(accNum).withdraw(withAmt);
                        break;

                    case 4:
                        System.out.print("Enter Source Account Number: ");
                        String src = sc.next();
                        System.out.println("Enter Destination Account Number: ");
                        String dest = sc.next();
                        System.out.println("Enter Transfer Amount: ");
                        double amt = sc.nextDouble();
                        bank.getAccount(src).transfer(bank.getAccount(dest), amt);
                        break;

                    case 5:
                        System.out.println("Enter Account Number: ");
                        accNum = sc.next();
                        Account acc = bank.getAccount(accNum);
                        System.out.println("Holder: " + acc.getAccountHolderName() +
                                           " | Balance: ₹" + acc.getBalance());
                        break;

                    case 6:
                        bank.showAllAccounts();
                        break;

                    case 7:
                        System.out.println("Enter Account Number to simulate threads: ");
                        accNum = sc.next();
                        Account threadAcc = bank.getAccount(accNum);

                        Thread t1 = new Thread(() -> {
                            try { threadAcc.deposit(2000); } catch (Exception e) {}
                        });
                        Thread t2 = new Thread(() -> {
                            try { threadAcc.withdraw(1000); } catch (Exception e) {}
                        });

                        t1.start();
                        t2.start();
                        t1.join();
                        t2.join();
                        System.out.println("Final Balance after threading: ₹" + threadAcc.getBalance());
                        break;

                    case 8:
                        System.out.println("Exiting... Thank you!");
                        System.exit(0);
                        break;

                    default:
                        System.out.println("Invalid choice! Please try again.");
                }

            } catch (InvalidNameException | InvalidAmountException |
                     InsufficientBalanceException | AccountNotFoundException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter valid numbers.");
                sc.nextLine();
            } catch (InterruptedException e) {
                System.out.println("Thread interrupted.");
            }
        }
    }
}

