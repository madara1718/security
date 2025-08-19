package com.example.demo.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("v1")
public class cusController {
    
    @GetMapping("/customer")
    public String getCustomer() {
        return "Customer data";
    }


    @GetMapping("/cum")
    public String index() {
        return "index cummer";
    }
}
