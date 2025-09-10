package com.example.securityapp.controller;


//import com.Olamiode310.SecuritApp.Entity.Employee;
//import com.Olamiode310.SecuritApp.Service.EmployeeService;
import com.example.securityapp.entity.Employee;
import com.example.securityapp.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api")
public class EmployeeController {

    @Autowired
    private com.example.securityapp.service.EmployeeService employeeService;

    @GetMapping("/employees")
    public List<Employee> getAllEmployees(){
        return employeeService.findAll();
    }

    @GetMapping("/employees/{id}")
    public Employee getEmployeeById(@PathVariable int id){
        return employeeService.findById(id);
    }

    @PostMapping("/employees")
    public Employee save(@RequestBody Employee employee){
        return employeeService.save(employee);
    }

    public void deleteEmployee(@PathVariable int id){
        employeeService.deleteById(id);
    }


}
