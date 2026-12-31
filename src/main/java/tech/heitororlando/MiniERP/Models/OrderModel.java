package tech.heitororlando.MiniERP.Models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import tech.heitororlando.MiniERP.Enums.OrderStatusEnum;

@Entity
@Table(name = "orders")
@NoArgsConstructor
@AllArgsConstructor
@Data
public class OrderModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "order_id",nullable = false)
    private Long orderId;

    @Column(name = "order_date",nullable = false)
    private String orderDate;
        
    @Enumerated(EnumType.STRING)
    @Column(name = "order_status",nullable = false)
    private OrderStatusEnum orderStatus = OrderStatusEnum.PENDING;

    @Column(name = "order_itens",nullable = false)
    private String orderItens;

    @Column(name = "order_total",nullable = false)
    private Double orderTotal;
    
    @ManyToOne
    @JoinColumn(name = "order_customer_id",nullable = false)
    private CustomerModel customer;

    @ManyToOne
    @JoinColumn(name = "order_Seller_id",nullable = false)
    private EmployeeModel seller;

    @ManyToOne
    @JoinColumn(name = "order_stocker_id",nullable = true)
    private EmployeeModel stocker;

}