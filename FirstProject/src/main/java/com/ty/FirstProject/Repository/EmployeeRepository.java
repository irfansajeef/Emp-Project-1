package com.ty.FirstProject.Repository;

import com.ty.FirstProject.Entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {


    //Salary Method



    @Query("select c from Employee c where c.name= :name and c.password = :password")
    Employee LoginByNameAndPassword(@Param("name") String name, @Param("password") String password);

    @Query("Select s FROM Employee s where lower(s.name) Like (concat('%',:name,'%') )")
    List<Employee>
    findByAllData(@Param("name")String name);

    int countById(@Param("id")Long id);


}
