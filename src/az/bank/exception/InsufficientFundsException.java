package az.bank.exception;

public class InsufficientFundsException extends BankException {
    public InsufficientFundsException(double balance, double amount) {
        super("Insufficient funds. Balance: " + balance +
                " AZN, Required amount: " + amount + " AZN");
    }
}