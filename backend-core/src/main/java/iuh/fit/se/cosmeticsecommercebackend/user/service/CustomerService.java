package iuh.fit.se.cosmeticsecommercebackend.user.service;

import iuh.fit.se.cosmeticsecommercebackend.user.Customer;

import java.util.List;

public interface CustomerService {
    public List<Customer> getAll();
    public Customer findById(Long id);
    public Customer create(Customer customer);
    public Customer update(Long id, Customer customer);
    public void delete(Long id);

    Customer findByAccountUsername(String username);
    Customer findByAccountId(Long accountId);
}
