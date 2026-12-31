package tech.heitororlando.MiniERP.Controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class OrderController {
    @GetMapping("/orders-customer")
    public String customerOrders() {
        return "customerOrders";
    }

    @GetMapping("/orders-employee")
    public String employeeOrders() {
        return "employeeOrders";
    }
    
}
