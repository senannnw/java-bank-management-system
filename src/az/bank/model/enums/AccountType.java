package az.bank.model.enums;

public enum AccountType {
    SAVINGS("Savings"),
    CURRENT("Current");

    private final String label;

    AccountType(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
