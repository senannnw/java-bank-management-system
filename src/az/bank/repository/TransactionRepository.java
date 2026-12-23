package az.bank.repository;

import az.bank.model.Transaction;
import java.util.LinkedList;

public class TransactionRepository {

    private final LinkedList<Transaction> transactions = new LinkedList<>();

    public void save(Transaction transaction) {
        transactions.addFirst(transaction);
    }

    public LinkedList<Transaction> findByAccountNumber(String accountNumber) {

        LinkedList<Transaction> result = new LinkedList<>();

        for (Transaction transaction : transactions) {
            if (accountNumber.equals(transaction.getFromAccount()) ||
                    accountNumber.equals(transaction.getToAccount())) {

                result.add(transaction);
            }
        }

        return result;
    }
}