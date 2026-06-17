package com.checkout.api.service;

import com.checkout.api.repository.CustomerRepository;
import com.checkout.api.model.Customer;

import java.util.List;
import java.util.Objects;
import java.util.function.Predicate;

public class CustomerService {

    private final CustomerRepository customerRepository = new CustomerRepository();

    public Customer createCustomer(String name, String phone, String email) { return customerRepository.save(name, phone, email); }

    public List<Customer> findAllCustomers() { return customerRepository.findAll(); }

    public Customer findCustomerById(long id) { return customerRepository.findById(id); }

    public List<Customer> findCustomersBy(Predicate<Customer> predicate) { return customerRepository.findAllBy(predicate); }

    public List<Customer> findActiveCustomers() { return customerRepository.findAllBy(Customer::isActive); }

    public List<Customer> findInactiveCustomers() { return customerRepository.findAllBy(customer -> !customer.isActive()); }

    public List<Customer> findCustomersByName(String name) {
        Objects.requireNonNull(name, "Nome não pode ser nulo");

        return customerRepository.findAllBy(customer -> customer.getName().toLowerCase().contains(name.strip().toLowerCase()));
    }

    public List<Customer> findCustomersByPhone(String phone) {
        Objects.requireNonNull(phone, "Telefone não pode ser nulo");

        return customerRepository.findAllBy(customer -> customer.getPhone().contains(phone.replaceAll("\\D", "")));
    }

    public List<Customer> findCustomersByEmail(String email) {
        Objects.requireNonNull(email, "Email não pode ser nulo");

        return customerRepository.findAllBy(customer -> customer.getEmail().contains(email.strip().toLowerCase()));
    }

    public Customer updateCustomer(long id, String name, String phone, String email) {
        Customer customer = findCustomerById(id);

        customer.update(name, phone, email);

        return customerRepository.update(customer);
    }

    public void deactivateCustomer(long id) {
        Customer customer = findCustomerById(id);

        customer.deactivate();

        customerRepository.update(customer);
    }

    public void activateCustomer(long id) {
        Customer customer = findCustomerById(id);

        customer.activate();

        customerRepository.update(customer);
    }

}
