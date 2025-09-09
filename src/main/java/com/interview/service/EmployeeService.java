package com.interview.service;

import com.interview.entity.Employee;
import com.interview.exception.EmployeNotFoundException;
import com.interview.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    @Autowired
    EmployeeRepository employeeRepository;

    public Employee createEmployee(Employee employee){
        return employeeRepository.save(employee);
    }

    public Employee updateEmployee(Long id, Employee updatedEmployee) {
        return employeeRepository.findById(id)
                .map(existing -> {
                    existing.setName(updatedEmployee.getName());
                    existing.setAge(updatedEmployee.getAge());
                    existing.setAddress(updatedEmployee.getAddress());
                    return employeeRepository.save(existing);
                })
                .orElseThrow(()-> new EmployeNotFoundException("Employee not found with id "+id)); // if not found return null
    }


    public Employee getEmployeeById(Long id){
        return employeeRepository.findById(id).orElseThrow(()-> new EmployeNotFoundException("Employee not found with id"+id) );
    }

    public List<Employee> getEmployeeSortedByAge() {
        return employeeRepository.findAllByOrderByAgeAsc();
    }

    public Employee deleteEmployee(Long id) {
        Optional<Employee> employee = employeeRepository.findById(id);
        if (employee.isPresent()) {
            employeeRepository.deleteById(id);
            return employee.get();
        } else {
            throw new EmployeNotFoundException("Employee not found with id " + id);
        }
    }
}
