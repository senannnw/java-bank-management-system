package az.bank.service;

import az.bank.model.Account;
import az.bank.model.Customer;
import az.bank.model.SavingsAccount;
import az.bank.model.CurrentAccount;
import az.bank.model.enums.AccountType;
import az.bank.model.enums.AccountStatus;
import az.bank.repository.AccountRepository;
import az.bank.exception.AccountNotFoundException;
import az.bank.exception.BankException;
import az.bank.util.IdGenerator;

import java.util.ArrayList;

public class AccountService {

    private final AccountRepository accountRepository;
    private final CustomerService customerService;

    public AccountService(AccountRepository accountRepository,
                          CustomerService customerService) {

        this.accountRepository = accountRepository;
        this.customerService = customerService;
    }

    public Account openAccount(int customerId, AccountType type) {

        Customer customer = customerService.getById(customerId);

        if (type == null) {
            throw new BankException("Invalid account type.");
        }

        String accountNumber;

        do {
            accountNumber = IdGenerator.generateAccountNumber();
        } while (accountRepository.findByAccountNumber(accountNumber) != null);

        Account account;

        switch (type) {
            case SAVINGS:
                account = new SavingsAccount(accountNumber, customer);
                break;

            case CURRENT:
                account = new CurrentAccount(accountNumber, customer, 500);
                break;

            default:
                throw new BankException("Invalid account type.");
        }

        accountRepository.save(account);

        return account;
    }

    public Account getByNumber(String accountNumber) {

        Account account = accountRepository.findByAccountNumber(accountNumber);

        if (account == null) {
            throw new AccountNotFoundException(accountNumber);
        }

        return account;
    }

    public ArrayList<Account> getCustomerAccounts(int customerId) {

        customerService.getById(customerId);

        return accountRepository.findByCustomerId(customerId);
    }

    public void blockAccount(String accountNumber) {

        Account account = getByNumber(accountNumber);

        if (account.getStatus() == AccountStatus.CLOSED) {
            throw new BankException("Closed account cannot be blocked.");
        }

        account.setStatus(AccountStatus.BLOCKED);
    }

    public void unblockAccount(String accountNumber) {

        Account account = getByNumber(accountNumber);

        if (account.getStatus() == AccountStatus.CLOSED) {
            throw new BankException("Closed account cannot be unblocked.");
        }

        account.setStatus(AccountStatus.ACTIVE);
    }

    public double getTotalBalance(int customerId) {

        ArrayList<Account> accounts = getCustomerAccounts(customerId);

        double totalBalance = 0;

        for (Account account : accounts) {
            totalBalance += account.getBalance();
        }

        return totalBalance;
    }

    public ArrayList<Account> getAllAccounts() {
        return accountRepository.findAll();
    }
    public void closeAccount(String accountNumber) {

        Account account = getByNumber(accountNumber);

        if (account.getStatus() == AccountStatus.CLOSED) {
            throw new BankException("Account is already closed.");
        }

        if (account.getBalance() != 0) {
            throw new BankException(
                    "Account balance must be zero before closing."
            );
        }

        account.setStatus(AccountStatus.CLOSED);
    }
}