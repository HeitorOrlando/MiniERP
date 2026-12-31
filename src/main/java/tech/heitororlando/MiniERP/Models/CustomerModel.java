package tech.heitororlando.MiniERP.Models;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CustomerModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "client_id",nullable = false)
    private Long clientId;

    @Column(name = "client_name",nullable = false)
    private String clientName;

    @Column(name = "client_password",nullable = false)
    private String clientPassword;

    @Column(name = "client_orders_id",nullable = false)
            @OneToMany(mappedBy = "customer")
            private List<OrderModel> clientOrders;

}       
