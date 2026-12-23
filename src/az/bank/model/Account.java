
package az.bank.model;

import az.bank.model.enums.AccountStatus;
import az.bank.model.enums.AccountType;

public abstract class Account {

    private final String accountNumber;
    private final Customer owner;
    private double balance;
    private AccountStatus status;

    public static final double DAILY_WITHDRAWAL_LIMIT = 2000;
    private double dailyWithdrawnAmount = 0;

    public Account(String accountNumber, Customer owner) {
        this.accountNumber = accountNumber;
        this.owner = owner;
        this.balance = 0;
        this.status = AccountStatus.ACTIVE;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public Customer getOwner() {
        return owner;
    }

    public double getBalance() {
        return balance;
    }

    public AccountStatus getStatus() {
        return status;
    }

    public void setStatus(AccountStatus status) {
        this.status = status;
    }

    public void withdraw(double amount) {
        this.balance -= amount;
    }

    public void deposit(double amount) {
        this.balance += amount;
    }

    public double getDailyWithdrawnAmount() {
        return dailyWithdrawnAmount;
    }

    public double getRemainingDailyLimit() {
        return DAILY_WITHDRAWAL_LIMIT - dailyWithdrawnAmount;
    }

    public void addDailyWithdrawal(double amount) {
        dailyWithdrawnAmount += amount;
    }

    public void resetDailyWithdrawal() {
        dailyWithdrawnAmount = 0;
    }

    public abstract boolean canWithdraw(double amount);

    public abstract AccountType getType();

    @Override
    public String toString() {
        return "Account Number: " + accountNumber
                + ", Owner: " + owner.getFullName()
                + ", Balance: " + String.format("%.2f", balance) + " AZN"
                + ", Status: " + status
                + ", Type: " + getType().getLabel();
    }
}
