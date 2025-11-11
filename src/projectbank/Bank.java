package projectbank;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class Bank {
    private final Map<String, Account> accounts = new ConcurrentHashMap<>();

    public String createAccount(String name) throws InvalidNameException {
        if (name == null || name.trim().isEmpty()) {
            throw new InvalidNameException("Name cannot be empty!");
        }

        String init = name.substring(0, Math.min(2, name.length())).toUpperCase();
        String accountNumber = init + (1000 + new Random().nextInt(9000));

        Account acc = new Account(accountNumber, name);
        accounts.put(accountNumber, acc);

        System.out.println("Account created successfully. Account Number: " + accountNumber);
        return accountNumber;
    }
    public void deposit(String accNo, double amount) throws AccountNotFoundException, InvalidAmountException {
        Account acc = accounts.get(accNo);
        if (acc == null) throw new AccountNotFoundException("Account not found!");
        acc.deposit(amount);
    }

    public void withdraw(String accNo, double amount)
            throws AccountNotFoundException, InvalidAmountException, InsufficientBalanceException {
        Account acc = accounts.get(accNo);
        if (acc == null) throw new AccountNotFoundException("Account not found!");
        acc.withdraw(amount);
    }

    public void transfer(String fromAccNo, String toAccNo, double amount)
            throws AccountNotFoundException, InvalidAmountException, InsufficientBalanceException {
        Account fromAcc = accounts.get(fromAccNo);
        Account toAcc = accounts.get(toAccNo);

        if (fromAcc == null || toAcc == null)
            throw new AccountNotFoundException("Source or Destination account not found!");

        synchronized (this) {
            fromAcc.withdraw(amount);
            toAcc.deposit(amount);
        }

        System.out.println("Transfer of " + amount + " from " + fromAccNo + " to " + toAccNo + " successful!");
    }

    public Account getAccount(String accNum) throws AccountNotFoundException {
        Account acc = accounts.get(accNum);
        if (acc == null) throw new AccountNotFoundException("Account not found!");
        return acc;
    }

    public List<Account> searchByName(String name) {
        return accounts.values().stream().filter(a -> a.getAccountHolderName().equalsIgnoreCase(name))
                .collect(Collectors.toList());
    }

    public void showAllAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts available.");
        } else {
            accounts.values().forEach(System.out::println);
        }
    }
}

