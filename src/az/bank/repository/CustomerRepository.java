
package az.bank.repository;

import az.bank.model.Customer;
import java.util.ArrayList;

public class CustomerRepository {

    private final ArrayList<Customer> customers = new ArrayList<>();

    public void save(Customer customer) {
        customers.add(customer);
    }

    public Customer findById(int id) {
        for (Customer customer : customers) {
            if (customer.getId() == id) {
                return customer;
            }
        }
        return null;
    }

    public Customer findByFinCode(String finCode) {
        for (Customer customer : customers) {
            if (customer.getFinCode().equalsIgnoreCase(finCode)) {
                return customer;
            }
        }
        return null;
    }

    public ArrayList<Customer> findAll() {
        return customers;
    }
}
