package org.example;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CalculatorController {

    @GetMapping("/add")
    public String add(@RequestParam double num1, @RequestParam double num2) {
        return "Result: " + (num1 + num2);
    }

    @GetMapping("/subtract")
    public String subtract(@RequestParam double num1, @RequestParam double num2) {
        return "Result: " + (num1 - num2);
    }

    @GetMapping("/multiply")
    public String multiply(@RequestParam double num1, @RequestParam double num2) {
        return "Result: " + (num1 * num2);
    }

    @GetMapping("/divide")
    public String divide(@RequestParam double num1, @RequestParam double num2) {
        if (num2 == 0) {
            return "Error: Division by zero is not allowed.";
        }
        return "Result: " + (num1 / num2);
    }
}
