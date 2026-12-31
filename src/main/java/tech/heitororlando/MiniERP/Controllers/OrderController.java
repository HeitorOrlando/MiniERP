package tech.heitororlando.MiniERP.Controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import tech.heitororlando.MiniERP.Enums.OrderStatusEnum;

@Controller
public class OrderController {
    @GetMapping("/orders-customer")
    public String customerOrders() {
        return "customerOrders";
    }

    @GetMapping("/orders-employee")
    public String employeeOrders(@RequestParam String status, Model model) {
    OrderStatusEnum orderStatus =
        OrderStatusEnum.valueOf(status.toUpperCase());
    model.addAttribute("orderStatus", orderStatus.getLabel());
    return "employeeOrders";
    }
}