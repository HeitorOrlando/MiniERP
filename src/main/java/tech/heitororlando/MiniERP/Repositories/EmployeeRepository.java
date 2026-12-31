package tech.heitororlando.MiniERP.Repositories;

import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository {
    void createEmployee(String employeeName, String employeePassword, String employeeRole);
    void getEmployeeById(Long employeeId);
    void getEmployeeByName(String employeeName);
    void updateEmployee(Long employeeId, String employeeName, String employeePassword, String employeeRole);
    void deleteEmployeeById(Long employeeId);
    void getEmployeeOrders(Long employeeId);
}
