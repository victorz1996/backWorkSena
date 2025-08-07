package com.sofka.parkback.rest;

import com.sofka.parkback.entity.Employee;
import com.sofka.parkback.service.EmployeeService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@AllArgsConstructor
@RequestMapping("/api/employees")
@CrossOrigin(origins = "http://localhost:5173")
public class EmployeeController {

    private final EmployeeService employeeService;
    @GetMapping("/{numberId}/{password}")
    public Employee loginEmployee(@PathVariable String numberId, @PathVariable String password) throws Exception {
        return employeeService.loginEmployee(numberId, password);
    }
}
