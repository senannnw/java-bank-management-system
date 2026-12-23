
package az.bank.service;

import az.bank.model.Customer;
import az.bank.repository.CustomerRepository;
import az.bank.exception.BankException;
import az.bank.util.IdGenerator;

import java.util.Locale;

public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public Customer register(String fullName, String finCode, String phone) {

        if (fullName == null || fullName.trim().isEmpty()) {
            throw new BankException("Full name cannot be empty");
        }

        if (finCode == null || finCode.length() != 7) {
            throw new BankException("FIN code must contain 7 characters");
        }

        for (int i = 0; i < finCode.length(); i++) {
            char character = finCode.charAt(i);

            if (!Character.isLetterOrDigit(character)) {
                throw new BankException("FIN code must contain only letters and digits");
            }
        }

        finCode = finCode.toUpperCase(Locale.ROOT);

        if (phone == null || !phone.startsWith("+994") || phone.length() != 13) {
            throw new BankException("Invalid phone number");
        }

        // Check duplicate FIN code
        if (customerRepository.findByFinCode(finCode)!=null) {
            throw new BankException("FIN code already exists.");
        }

        Customer customer = new Customer(
                IdGenerator.nextCustomerId(),
                fullName.trim(),
                finCode,
                phone
        );

        // Save customer to repository
        customerRepository.save(customer);

        return customer;
    }

    public Customer getById(int id) {
        Customer customer = customerRepository.findById(id);

        if (customer == null) {
            throw new BankException("Customer not found. ID: " + id);
        }

        return customer;
    }
}
