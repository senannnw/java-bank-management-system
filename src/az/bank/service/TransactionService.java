
package az.bank.service;

import az.bank.model.Account;
import az.bank.model.Transaction;
import az.bank.model.InterestBearing;
import az.bank.model.enums.AccountStatus;
import az.bank.model.enums.TransactionType;
import az.bank.repository.TransactionRepository;
import az.bank.exception.BankException;
import az.bank.exception.InvalidAmountException;
import az.bank.exception.AccountBlockedException;
import az.bank.exception.InsufficientFundsException;
import az.bank.util.IdGenerator;

import java.util.LinkedList;

public class TransactionService {

    private final AccountService accountService;
    private final TransactionRepository transactionRepository;

    public TransactionService(AccountService accountService,
                              TransactionRepository transactionRepository) {
        this.accountService = accountService;
        this.transactionRepository = transactionRepository;
    }

    private void validateAmount(double amount) {

        if (Double.isNaN(amount) || Double.isInfinite(amount)
                || amount <= 0) {
            throw new InvalidAmountException(
                    "Amount must be a positive finite number."
            );
        }

        if (amount > 10000) {
            throw new InvalidAmountException(
                    "Amount cannot exceed 10000 AZN."
            );
        }
    }

    private void validateAccount(Account account) {

        if (account.getStatus() != AccountStatus.ACTIVE) {
            throw new AccountBlockedException(
                    account.getAccountNumber()
            );
        }
    }

    private void validateDailyLimit(Account account, double amount) {

        if (amount > account.getRemainingDailyLimit()) {
            throw new BankException(
                    "Daily withdrawal limit exceeded. Remaining limit: "
                            + String.format("%.2f",
                            account.getRemainingDailyLimit())
                            + " AZN"
            );
        }
    }

    public Transaction deposit(String accountNumber, double amount) {

        validateAmount(amount);

        Account account = accountService.getByNumber(accountNumber);

        validateAccount(account);

        account.deposit(amount);

        Transaction transaction = new Transaction(
                IdGenerator.nextTransactionId(),
                TransactionType.DEPOSIT,
                amount,
                null,
                accountNumber,
                "Money deposited successfully."
        );

        transactionRepository.save(transaction);

        return transaction;
    }

    public Transaction withdraw(String accountNumber, double amount) {

        validateAmount(amount);

        Account account = accountService.getByNumber(accountNumber);

        validateAccount(account);

        validateDailyLimit(account, amount);

        if (!account.canWithdraw(amount)) {
            throw new InsufficientFundsException(
                    account.getBalance(), amount
            );
        }

        account.withdraw(amount);

        account.addDailyWithdrawal(amount);

        Transaction transaction = new Transaction(
                IdGenerator.nextTransactionId(),
                TransactionType.WITHDRAW,
                amount,
                accountNumber,
                null,
                "Money withdrawn successfully."
        );

        transactionRepository.save(transaction);

        return transaction;
    }

    public Transaction transfer(String from, String to, double amount) {

        validateAmount(amount);

        if (from.equals(to)) {
            throw new BankException(
                    "Cannot transfer money to the same account."
            );
        }

        Account fromAccount = accountService.getByNumber(from);
        Account toAccount = accountService.getByNumber(to);

        validateAccount(fromAccount);
        validateAccount(toAccount);

        double commission = 0;

        if (fromAccount.getOwner().getId() !=
                toAccount.getOwner().getId()) {

            commission = Math.max(amount * 0.01, 0.50);
        }

        double totalAmount = amount + commission;

        if (!fromAccount.canWithdraw(totalAmount)) {
            throw new InsufficientFundsException(
                    fromAccount.getBalance(), totalAmount
            );
        }

        fromAccount.withdraw(totalAmount);
        toAccount.deposit(amount);

        Transaction transaction = new Transaction(
                IdGenerator.nextTransactionId(),
                TransactionType.TRANSFER,
                amount,
                from,
                to,
                "Transfer successful. Commission: "
                        + String.format("%.2f", commission) + " AZN"
        );

        transactionRepository.save(transaction);

        return transaction;
    }

    public void applyInterest() {

        for (Account account : accountService.getAllAccounts()) {

            if (account instanceof InterestBearing &&
                    account.getStatus() == AccountStatus.ACTIVE) {

                InterestBearing interestBearing =
                        (InterestBearing) account;

                double interest = interestBearing.calculateInterest();

                if (interest > 0) {

                    account.deposit(interest);

                    Transaction transaction = new Transaction(
                            IdGenerator.nextTransactionId(),
                            TransactionType.INTEREST,
                            interest,
                            null,
                            account.getAccountNumber(),
                            "Monthly interest applied."
                    );

                    transactionRepository.save(transaction);
                }
            }
        }
    }

    public LinkedList<Transaction> getHistory(String accountNumber) {

        accountService.getByNumber(accountNumber);

        return transactionRepository.findByAccountNumber(accountNumber);
    }

    public void resetDailyLimits() {

        for (Account account : accountService.getAllAccounts()) {
            account.resetDailyWithdrawal();
        }
    }
}
