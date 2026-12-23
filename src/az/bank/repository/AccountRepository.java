
package az.bank.repository;

import az.bank.model.Account;
import java.util.ArrayList;

public class AccountRepository {

    private final ArrayList<Account> accounts = new ArrayList<>();

    public void save(Account account) {
        accounts.add(account);
    }

    public Account findByAccountNumber(String accountNumber) {
        for (Account account : accounts) {
            if (account.getAccountNumber().equals(accountNumber)) {
                return account;
            }
        }
        return null;
    }

    public ArrayList<Account> findByCustomerId(int customerId) {
        ArrayList<Account> result = new ArrayList<>();

        for (Account account : accounts) {
            if (account.getOwner().getId() == customerId) {
                result.add(account);
            }
        }

        return result;
    }

    public ArrayList<Account> findAll() {
        return accounts;
    }
}
