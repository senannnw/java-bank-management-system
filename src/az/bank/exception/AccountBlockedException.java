package az.bank.exception;

import az.bank.model.Account;

public class AccountBlockedException extends BankException {
    public AccountBlockedException(String accountNumber){
        super("Account is blocked: " + accountNumber);
    }
}
