
package com.example.demo;

import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CustomerService {

    private final List<Customer> customers = new ArrayList<>();
    private Long nextId = 1L;

    public List<Customer> getAllCustomers() {
        return customers;
    }

    public Optional<Customer> getCustomerById(Long id) {
        return customers.stream()
                .filter(customer -> customer.getId().equals(id))
                .findFirst();
    }

    public Customer addCustomer(Customer customer) {
        customer.setId(nextId++);
        customers.add(customer);
        return customer;
    }

    public Optional<Customer> updateCustomer(Long id, Customer updatedCustomer) {
        Optional<Customer> existing = getCustomerById(id);

        if (existing.isPresent()) {
            Customer customer = existing.get();
            customer.setFirstName(updatedCustomer.getFirstName());
            customer.setLastName(updatedCustomer.getLastName());
            customer.setEmail(updatedCustomer.getEmail());
        }

        return existing;
    }

    public boolean deleteCustomer(Long id) {
        return customers.removeIf(customer -> customer.getId().equals(id));
    }

    public List<Customer> searchByName(String name) {
        return customers.stream()
                .filter(customer ->
                        (customer.getFirstName() + " " + customer.getLastName())
                                .toLowerCase().contains(name.toLowerCase()))
                .toList();
    }
}
