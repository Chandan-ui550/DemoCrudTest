package com.interview.service;

import com.interview.entity.Employee;
import com.interview.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    @Autowired
    EmployeeRepository employeeRepository;

    public Employee createEmployee(Employee employee){
        return employeeRepository.save(employee);
    }

    public Employee getEmployeeById(Long id){
        return employeeRepository.findById(id).orElse(null);
    }
    public List<Employee> getEmployeeSortedByAge() {
        return employeeRepository.findAllByOrderByAgeAsc();
    }
}
