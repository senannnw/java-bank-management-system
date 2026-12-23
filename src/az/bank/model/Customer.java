package az.bank.model;

public class Customer {

    private int id;
    private String fullName;
    private String finCode;
    private String phone;


    public Customer(int id, String fullName, String finCode, String phone)
    {
        this.id = id;
        this.fullName = fullName;
        this.finCode = finCode;
        this.phone = phone;
    }
    public int getId(){
        return id;
    }
    public String getFullName(){
        return fullName;
    }
    public String getFinCode(){
    return finCode;
    }
    public String getPhone(){
        return phone;
    }

    @Override
    public String toString() {
        return "Customer{" +
                "id=" + id +
                ", fullName='" + fullName + '\'' +
                ", finCode='" + finCode + '\'' +
                ", phone='" + phone + '\'' +
                '}';
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Customer)) {
            return false;
        }

        Customer customer = (Customer) obj;

        return finCode.equalsIgnoreCase(customer.finCode);
    }

    @Override
    public int hashCode() {
        return finCode.toUpperCase(java.util.Locale.ROOT).hashCode();
    }
}