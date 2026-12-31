package tech.heitororlando.MiniERP.Controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class CustomerController {
    @GetMapping("/customer-register")
    public String customerRegister() {
        return "customerRegister";
    }
    
}
