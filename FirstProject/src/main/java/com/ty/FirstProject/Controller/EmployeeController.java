package com.ty.FirstProject.Controller;

import com.ty.FirstProject.Entity.Employee;
import com.ty.FirstProject.Modal.EmployeeModal;
import com.ty.FirstProject.Response.ResponseHandler;
import com.ty.FirstProject.Service.EmployeeService;
import com.ty.FirstProject.Validation.Validation;
import org.springframework.boot.autoconfigure.ldap.embedded.EmbeddedLdapProperties;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

   @RestController
   @RequestMapping("/api")

    public class EmployeeController {
       private final EmployeeService employeeService;

       public EmployeeController(EmployeeService employeeService) {
           this.employeeService = employeeService;
       }

       @PostMapping("/register")
       public ResponseEntity<?> register(@RequestBody EmployeeModal model) {
           EmployeeModal saved = employeeService.register(model);
           return ResponseHandler.generate(saved, "User registered successfully", HttpStatus.OK);
       }

       @DeleteMapping("/delete/{id}")
       public ResponseEntity<String> deleteById(@PathVariable Long id) {
           employeeService.deleteById(id);
           return ResponseEntity.ok("User with ID " + id + " deleted successfully.");

       }

       @GetMapping("/list")
       public ResponseEntity<List<Employee>> getList() {
           List<Employee> sampleList = employeeService.getList();
           return ResponseEntity.ok(sampleList);
       }

       @PutMapping("list/{id}")
       public ResponseEntity<?> update(@RequestBody EmployeeModal employeesModel, @PathVariable("id") Long id) {

           try {
               employeeService.update(employeesModel, id);
               return ResponseHandler.generate(null, "User registered successfully", HttpStatus.OK);
           } catch (Validation e) {
               return ResponseHandler.generate(e.getError(), "failed", HttpStatus.BAD_REQUEST);
           }

       }

       @GetMapping("/users/{id}")
       public ResponseEntity<?> getUserById(@PathVariable Long id) {
           Employee user = employeeService.find(id);
           return ResponseEntity.ok(user);

       }

       @PostMapping("/login")
       public ResponseEntity<?> login(@RequestBody EmployeeModal employeesModel) {

               employeeService.Login(employeesModel);

               return ResponseHandler.generate(null, "login successful", HttpStatus.OK);

       }
       //  exception handler  in single controller
//       //@ExceptionHandler(Validation.class)
//       public ResponseEntity<?> handleValidation(Validation e) {
//           return ResponseHandler.generate(
//                   e.getError(),
//                   "failed",
//                   HttpStatus.BAD_REQUEST
//           );
//       }

   }