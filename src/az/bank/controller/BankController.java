
package az.bank.controller;

import az.bank.model.Account;
import az.bank.model.Customer;
import az.bank.model.Transaction;
import az.bank.model.enums.AccountType;
import az.bank.service.CustomerService;
import az.bank.service.AccountService;
import az.bank.service.TransactionService;
import az.bank.exception.BankException;
import az.bank.util.InputHelper;
import az.bank.util.ReceiptPrinter;

import java.util.ArrayList;
import java.util.LinkedList;

public class BankController {

    private final CustomerService customerService;
    private final AccountService accountService;
    private final TransactionService transactionService;

    public BankController(CustomerService customerService,
                          AccountService accountService,
                          TransactionService transactionService) {

        this.customerService = customerService;
        this.accountService = accountService;
        this.transactionService = transactionService;
    }

    private void showMenu() {

        System.out.println("\n========== BANK SYSTEM ==========");
        System.out.println("1. Register Customer");
        System.out.println("2. Open Account");
        System.out.println("3. Deposit Money");
        System.out.println("4. Withdraw Money");
        System.out.println("5. Transfer Money");
        System.out.println("6. Account Information");
        System.out.println("7. Customer Accounts");
        System.out.println("8. Transaction History");
        System.out.println("9. Block / Unblock Account");
        System.out.println("10. Apply Monthly Interest");
        System.out.println("11. Close Account");
        System.out.println("12. New Day");
        System.out.println("0. Exit");
        System.out.println("=================================");
    }

    public void start() {

        while (true) {

            showMenu();

            int choice = InputHelper.readInt("Select an option: ");

            try {
                switch (choice) {

                    case 1:
                        handleRegister();
                        break;

                    case 2:
                        handleOpenAccount();
                        break;

                    case 3:
                        handleDeposit();
                        break;

                    case 4:
                        handleWithdraw();
                        break;

                    case 5:
                        handleTransfer();
                        break;

                    case 6:
                        handleAccountInfo();
                        break;

                    case 7:
                        handleCustomerAccounts();
                        break;

                    case 8:
                        handleHistory();
                        break;

                    case 9:
                        handleBlockUnblock();
                        break;

                    case 10:
                        handleInterest();
                        break;

                    case 11:
                        handleCloseAccount();
                        break;

                    case 12:
                        handleNewDay();
                        break;

                    case 0:
                        System.out.println("Thank you for using our bank.");
                        return;

                    default:
                        System.out.println("Invalid menu option.");
                }

            } catch (BankException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private void handleRegister() {

        String fullName = InputHelper.readString("Full name: ");
        String finCode = InputHelper.readString("FIN code: ");
        String phone = InputHelper.readString("Phone number: ");

        Customer customer = customerService.register(
                fullName, finCode, phone
        );

        System.out.println("Customer registered successfully.");
        System.out.println("Customer ID: " + customer.getId());
    }

    private void handleOpenAccount() {

        int customerId = InputHelper.readInt("Customer ID: ");

        System.out.println("1. Savings Account");
        System.out.println("2. Current Account");

        int choice = InputHelper.readInt("Account type: ");

        AccountType type;

        switch (choice) {

            case 1:
                type = AccountType.SAVINGS;
                break;

            case 2:
                type = AccountType.CURRENT;
                break;

            default:
                throw new BankException("Invalid account type.");
        }

        Account account = accountService.openAccount(customerId, type);

        System.out.println("Account opened successfully.");
        System.out.println("Account number: " + account.getAccountNumber());
    }

    private void handleDeposit() {

        String accountNumber = InputHelper.readString("Account number: ");
        double amount = InputHelper.readDouble("Amount: ");

        Transaction transaction = transactionService.deposit(
                accountNumber, amount
        );

        System.out.println(ReceiptPrinter.printReceipt(transaction));

        Account account = accountService.getByNumber(accountNumber);

        System.out.printf("New balance: %.2f AZN%n", account.getBalance());
    }

    private void handleWithdraw() {

        String accountNumber = InputHelper.readString("Account number: ");
        double amount = InputHelper.readDouble("Amount: ");

        Transaction transaction = transactionService.withdraw(
                accountNumber, amount
        );

        System.out.println(ReceiptPrinter.printReceipt(transaction));

        Account account = accountService.getByNumber(accountNumber);

        System.out.printf("New balance: %.2f AZN%n", account.getBalance());
    }

    private void handleTransfer() {

        String from = InputHelper.readString("Sender account: ");
        String to = InputHelper.readString("Receiver account: ");
        double amount = InputHelper.readDouble("Amount: ");

        Transaction transaction = transactionService.transfer(
                from, to, amount
        );

        System.out.println(ReceiptPrinter.printReceipt(transaction));
    }

    private void handleAccountInfo() {

        String accountNumber = InputHelper.readString("Account number: ");

        Account account = accountService.getByNumber(accountNumber);

        System.out.println(account);
    }

    private void handleCustomerAccounts() {

        int customerId = InputHelper.readInt("Customer ID: ");

        ArrayList<Account> accounts =
                accountService.getCustomerAccounts(customerId);

        if (accounts.isEmpty()) {

            System.out.println("No accounts found.");

        } else {

            for (Account account : accounts) {
                System.out.println(account);
            }
        }

        double totalBalance =
                accountService.getTotalBalance(customerId);

        System.out.printf("Total balance: %.2f AZN%n", totalBalance);
    }

    private void handleHistory() {

        String accountNumber = InputHelper.readString("Account number: ");

        Account account = accountService.getByNumber(accountNumber);

        LinkedList<Transaction> history =
                transactionService.getHistory(accountNumber);

        System.out.println(
                ReceiptPrinter.printStatement(account, history)
        );
    }

    private void handleBlockUnblock() {

        String accountNumber = InputHelper.readString("Account number: ");

        System.out.println("1. Block Account");
        System.out.println("2. Unblock Account");

        int choice = InputHelper.readInt("Select an option: ");

        switch (choice) {

            case 1:
                accountService.blockAccount(accountNumber);
                System.out.println("Account blocked successfully.");
                break;

            case 2:
                accountService.unblockAccount(accountNumber);
                System.out.println("Account unblocked successfully.");
                break;

            default:
                throw new BankException("Invalid option.");
        }
    }

    private void handleInterest() {

        transactionService.applyInterest();

        System.out.println("Monthly interest applied successfully.");
    }

    private void handleCloseAccount() {

        String accountNumber =
                InputHelper.readString("Account number: ");

        accountService.closeAccount(accountNumber);

        System.out.println("Account closed successfully.");
    }

    private void handleNewDay() {

        transactionService.resetDailyLimits();

        System.out.println(
                "Daily withdrawal limits reset successfully."
        );
    }
}
