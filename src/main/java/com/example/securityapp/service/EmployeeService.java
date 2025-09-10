package com.example.securityapp.service;


import com.example.securityapp.entity.Employee;
import com.example.securityapp.respository.EmployeeRespository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
public class EmployeeService{

    @Autowired
    EmployeeRespository EmployeeRepository;


    public List<Employee> findAll(){
        return EmployeeRepository.findAll();
    }

    //get single Employee
    public Employee findById(Integer id){
        return EmployeeRepository.findById(id).get();
    }

    public Employee save(Employee employee){
        return  EmployeeRepository.save(employee);
    }

    public void deleteById(Integer id){
        EmployeeRepository.deleteById(id);
    }
}
