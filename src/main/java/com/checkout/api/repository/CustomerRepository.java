package com.checkout.api.repository;

import com.checkout.api.model.Customer;

import java.util.*;
import java.util.function.Predicate;

public class CustomerRepository {

    private final Map<Long, Customer> customers = new LinkedHashMap<>();
    private long id = 0L;

    public Customer save(String name, String phone, String email) {
        Customer customer = new Customer(++id, name, phone, email);
        customers.put(id, customer);
        return new Customer(customer);
    }

    public List<Customer> findAll() {
        return customers.values()
                .stream()
                .map(Customer::new)
                .toList();
    }

    public Customer findById(long id) {
        Customer customer = customers.get(id);

        if (customer == null) throw new NoSuchElementException("Cliente não encontrado");

        return new Customer(customer);
    }

    public List<Customer> findAllBy(Predicate<Customer> predicate) {
        return customers.values()
                .stream()
                .filter(predicate)
                .map(Customer::new)
                .toList();
    }

    public Customer update(Customer updatedCustomer) {
        if (!customers.containsKey(updatedCustomer.getId())) throw new NoSuchElementException("Cliente não encontrado");

        customers.put(updatedCustomer.getId(), new Customer(updatedCustomer));

        return new Customer(updatedCustomer);
    }

}
