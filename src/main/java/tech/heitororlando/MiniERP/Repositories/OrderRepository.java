package tech.heitororlando.MiniERP.Repositories;

import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepository {
    void getOrdersByStatus(String status);
    void getOrdersByCustomerId(Long customerId);
    void getOrdersBySellerId(Long sellerId);
    void getOrdersByEmployeeId(Long employeeId);
    void updateOrderStatusToConfirmed(Long orderId, String status, String stockerId);
    void updateOrderStatusToShipped(Long orderId, String status);
    void createOrder(Long customerId, Long sellerId, String orderItens, String status);
}
