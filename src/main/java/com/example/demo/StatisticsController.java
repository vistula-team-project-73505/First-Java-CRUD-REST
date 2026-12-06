
package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class StatisticsController {

    private final CustomerService customerService;

    public StatisticsController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @GetMapping("/api/customers/statistics")
    public Map<String, Object> getStatistics() {
        return Map.of(
                "totalCustomers", customerService.getAllCustomers().size(),
                "contributorStudentId", "73505"
        );
    }
}
