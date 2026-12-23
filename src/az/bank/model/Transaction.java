package az.bank.model;
import az.bank.model.enums.TransactionType;
public class Transaction {
    private final int id;
    private final TransactionType type;
    private final double amount;
    private final String fromAccount;
    private final String toAccount;
    private final String description;

    public Transaction(int id, TransactionType type, double amount, String fromAccount, String toAccount, String description) {
        this.id = id;
        this.type = type;
        this.amount = amount;
        this.fromAccount = fromAccount;
        this.toAccount = toAccount;
        this.description = description;
    }

    public int getId() {
        return id;
    }

    public TransactionType getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }

    public String getFromAccount() {
        return fromAccount;
    }

    public String getToAccount() {
        return toAccount;
    }

    public String getDescription() {
        return description;
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "id=" + id +
                ", type=" + type +
                ", amount=" + amount +
                ", fromAccount='" + fromAccount + '\'' +
                ", toAccount='" + toAccount + '\'' +
                ", description='" + description + '\'' +
                '}';
    }
}
