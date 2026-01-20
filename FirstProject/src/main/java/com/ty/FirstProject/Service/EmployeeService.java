package com.ty.FirstProject.Service;

import com.ty.FirstProject.Entity.Employee;
import com.ty.FirstProject.Exception.UserNotFound;
import com.ty.FirstProject.Modal.EmployeeModal;
import com.ty.FirstProject.Repository.EmployeeRepository;
import com.ty.FirstProject.Validation.Validation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.ldap.embedded.EmbeddedLdapProperties;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;

@Service
public class EmployeeService {
    // constructer injection

    private EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    //Register method

    public EmployeeModal register(EmployeeModal employeesModal) {
        List<String> error = new ArrayList<>();

        Employee employee = new Employee();

        employee.setName(employeesModal.getName());

        employee.setEmail(employeesModal.getEmail());

        employee.setPassword(employeesModal.getPassword());
        employeeRepository.save(employee);
        return employeesModal;
    }

    //Method for deleting

    public void deleteById(Long id) {
        if (!employeeRepository.existsById(id)) {
            throw new UserNotFound("User not found with id:" + id);
        }
        employeeRepository.deleteById(id);
    }

    //method for Updating

    public Employee update(EmployeeModal employeeModal, Long id) {
        List<String> error = new ArrayList<>();
        if (employeeModal.getName() == null || employeeModal.getName().isEmpty()) {
            error.add("error");
        }
        int count = employeeRepository.countById(id);
        if (count == 0) {
            error.add("not found");
        }
        if (!error.isEmpty()) {
            throw new Validation(error, "error");
        }
        Employee sample = employeeRepository.findById(id).orElseThrow(() ->
                new UserNotFound("Client not found" + id));

        sample.setName(employeeModal.getName());
        sample.setPassword(employeeModal.getPassword());
        sample.setEmail(employeeModal.getEmail());
        return employeeRepository.save(sample);
    }


    //Method for Login

    public void Login(EmployeeModal employeesModel) {
        List<String> error = new ArrayList<>();

        Employee employees = employeeRepository.LoginByNameAndPassword(employeesModel.getName(), employeesModel.getPassword());
        if (employees == null) {
            error.add("Invalid mail id or Password");
        }
        if (!error.isEmpty()) {
            throw new Validation(error, "error");
        }
    }


    //Search Method


    public List<Employee> searchAll(String name) {
        return employeeRepository.findByAllData(name);

    }

    public List<Employee> getList() {
        return employeeRepository.findAll();
    }

    public Employee find(Long id) {
        return employeeRepository.findById(id).orElseThrow(() -> new UserNotFound("client not found " + id));
    }
}
