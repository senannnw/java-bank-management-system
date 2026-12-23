package az.bank.util;
import az.bank.model.Account;
import az.bank.model.Transaction;
import java.util.LinkedList;
public class ReceiptPrinter {
    public static String printReceipt(Transaction transaction) {
        StringBuilder receipt = new StringBuilder();

        receipt.append("==============================\n");
        receipt.append("        BANK RECEIPT\n");
        receipt.append("==============================\n");

        receipt.append("Transaction ID: ")
                .append(transaction.getId()).append("\n");
        receipt.append("Type: ")
                .append(transaction.getType()).append("\n");
        receipt.append("Amount: ")
                .append(String.format("%.2f", transaction.getAmount()))
                .append(" AZN\n");
        if (transaction.getFromAccount() != null) {
            receipt.append("From Account: ")
                    .append(transaction.getFromAccount()).append("\n");
        }
        if (transaction.getToAccount() != null) {
            receipt.append("To Account: ")
                    .append(transaction.getToAccount()).append("\n");
        }
        receipt.append("Description: ")
                .append(transaction.getDescription()).append("\n");
        receipt.append("==============================\n");

        return receipt.toString();
    }
    public static String printStatement(Account account,LinkedList<Transaction> history) {

        StringBuilder statement = new StringBuilder();

        statement.append("==============================\n");
        statement.append("       ACCOUNT STATEMENT\n");
        statement.append("==============================\n");

        statement.append("Account Number: ")
                .append(account.getAccountNumber()).append("\n");

        statement.append("Owner: ")
                .append(account.getOwner().getFullName()).append("\n");

        statement.append("Balance: ")
                .append(String.format("%.2f", account.getBalance()))
                .append(" AZN\n");

        statement.append("------------------------------\n");

        if (history.isEmpty()) {
            statement.append("No transactions found.\n");
        } else {
            for (Transaction transaction : history) {
                statement.append(printReceipt(transaction));
            }
        }

        return statement.toString();
    }
}