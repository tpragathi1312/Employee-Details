package controller;
 import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import model.employee;

@RestController
@RequestMapping("/employees")
public class Employeecontroller {

    private List<employee> employees = new ArrayList<>();

    
    @PostMapping
    public String addEmployee(@RequestBody employee emp) {
        emp.setSalary(emp.getSalary()); // auto salaryBand
        employees.add(emp);
        return "Employee added successfully";
    }

    
    @GetMapping
    public List<employee> getAllEmployees() {
        return employees;
    }

    
    @GetMapping("/{id}")
    public employee getEmployeeById(@PathVariable int id) {
        return employees.stream()
                .filter(e -> e.getId() == id)
                .findFirst()
                .orElse(null);
    }

    
    @PutMapping("/{id}")
    public String updateEmployee(@PathVariable int id, @RequestBody employee updatedEmp) {

        for (employee existingEmp : employees) {

            if (existingEmp.getId() == id) {

               
                if (!existingEmp.getDepartment().equals(updatedEmp.getDepartment())) {
                    return "Department cannot be changed";
                }

                
                if (!existingEmp.getDesignation().equals(updatedEmp.getDesignation())) {
                    if (updatedEmp.getSalary() <= existingEmp.getSalary()) {
                        return "Salary must be increased to change designation";
                    }
                }

                existingEmp.setName(updatedEmp.getName());
                existingEmp.setDesignation(updatedEmp.getDesignation());
                existingEmp.setSalary(updatedEmp.getSalary()); // recalculates salaryBand

                return "Employee updated successfully";
            }
        }
        return "Employee not found";
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable int id) {
        employees.removeIf(emp -> emp.getId() == id);
        return "Employee deleted successfully";
    }
}
