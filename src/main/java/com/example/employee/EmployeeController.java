package com.example.employee;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.ui.Model;


@Controller
public class EmployeeController {

    private final EmployeeRepository employeeRepository;

    public EmployeeController(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @GetMapping("/employees")
    public String employees(Model model, @RequestParam(required = false) String keyword) {

        if (keyword != null && !keyword.isEmpty()) {
            model.addAttribute("employees", employeeRepository.findByNameContaining(keyword));

        } else {
            model.addAttribute("employees", employeeRepository.findAll());
        }

        

        

        return "employees";
    }

    @PostMapping("/employees/add")
    public String addEmployee(@RequestParam String name, @RequestParam int salary) {
        
        Employee employee = new Employee(name, salary);
        employeeRepository.save(employee);

        return "redirect:/employees";
    }

    @PostMapping("/employees/delete/{id}")
    public String deleteEmployee(@PathVariable Long id) {

        employeeRepository.deleteById(id);

        return "redirect:/employees";
    }
    
    @GetMapping("/employees/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {

        Employee employee = employeeRepository.findById(id).orElseThrow();

        model.addAttribute("employee" , employee);

        return "edit";
    }

    @PostMapping("/employees/update/{id}")
    public String updateEmployee(@PathVariable Long id, @RequestParam String name, @RequestParam int salary) {

        Employee employee = employeeRepository.findById(id).orElseThrow();

        employee.setName(name);
        employee.setSalary(salary);

        employeeRepository.save(employee);

        return "redirect:/employees";
        
    }

    
}
