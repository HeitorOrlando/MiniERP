package tech.heitororlando.MiniERP.Models;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import tech.heitororlando.MiniERP.Enums.RoleEnum;

@Entity
@Table(name = "employees")
@NoArgsConstructor
@AllArgsConstructor
@Data
public class EmployeeModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "employee_id",nullable = false)
    private Long employeeId;

    @Column(name = "employee_name",nullable = false)
    private String employeeName;

    @Column(name = "employee_username",nullable = false)
    private String employeeUsername;

    @Column(name = "employee_password",nullable = false)
    private String employeePassword;

    @Enumerated(EnumType.STRING)
    @Column(name = "employee_role", nullable = false)
    private RoleEnum employeeRole;

    @Column(name = "seller_orders_id")
            @OneToMany(mappedBy = "seller")
            private List<OrderModel> sellerOrderModels;

    @Column(name = "stocker_orders_id")
    @OneToMany(mappedBy = "stocker")
    private List<OrderModel> stockerOrderModels;
}
