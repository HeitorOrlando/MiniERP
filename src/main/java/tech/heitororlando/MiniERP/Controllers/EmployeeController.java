package tech.heitororlando.MiniERP.Controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class EmployeeController {
    @GetMapping("/employee-register")
    public String employeeRegister() {
        return "employeeRegister";
    }
}
