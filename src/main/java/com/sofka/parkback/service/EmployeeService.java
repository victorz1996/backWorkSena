package com.sofka.parkback.service;

import com.sofka.parkback.entity.Employee;
import com.sofka.parkback.repository.EmployeeRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class EmployeeService {
    private final EmployeeRepository employeeRepository;

    public Employee loginEmployee(String numberId, String password) throws Exception {
        Employee dbEmployee = employeeRepository.findEmployeeByNumberId(numberId);
        if(dbEmployee != null && dbEmployee.getPassword().equals(password)) {
            return dbEmployee;
        }
        throw new Exception("Sus crendenciales no son validas");
    }
}
