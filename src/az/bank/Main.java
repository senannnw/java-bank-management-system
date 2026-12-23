package az.bank;
import az.bank.controller.BankController;
import az.bank.repository.CustomerRepository;
import az.bank.repository.AccountRepository;
import az.bank.repository.TransactionRepository;
import az.bank.service.CustomerService;
import az.bank.service.AccountService;
import az.bank.service.TransactionService;

public class Main {

    public static void main(String[] args) {

        CustomerRepository customerRepository =
                new CustomerRepository();
        AccountRepository accountRepository =
                new AccountRepository();
        TransactionRepository transactionRepository =
                new TransactionRepository();
        CustomerService customerService =
                new CustomerService(customerRepository);
        AccountService accountService =
                new AccountService(accountRepository, customerService);
        TransactionService transactionService =
                new TransactionService(accountService, transactionRepository);
        BankController controller = new BankController(
                customerService,
                accountService,
                transactionService
        );
        controller.start();
    }
}