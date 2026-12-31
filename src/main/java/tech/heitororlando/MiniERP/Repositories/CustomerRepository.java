package tech.heitororlando.MiniERP.Repositories;

import org.springframework.stereotype.Repository;

@Repository
public interface CustomerRepository {
    void createCustomer(String customerName, String password);
    void getCustomerById(Long customerId);
    void getCustomerByName(String customerName);
    void updateCustomer(Long customerId, String customerName, String password);
    void deleteCustomerById(Long customerId);
    void getCustomerOrders(Long customerId);
}
