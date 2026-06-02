package com.km.erp.erpcore.foundation;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/employees")
public class EmployeeController {

    private final List<EmployeeDto> employees = new ArrayList<>();

    @GetMapping("/test")
    public String test() {
        return "employeeList";
    }

    @PostMapping
    public String save(@RequestBody EmployeeDto dto) {
        employees.add(dto);
        return "saved";
    }

    @GetMapping
    public List<EmployeeDto> findAll() {
        return employees;
    }

    @GetMapping("/{id}")
    public EmployeeDto findById(@PathVariable Long id) {
        return employees.stream()
                .filter(employee -> employee.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @PutMapping("/{id}")
    public String update(@PathVariable Long id, @RequestBody EmployeeDto dto) {
        for (EmployeeDto employee : employees) {
            if (employee.getId().equals(id)) {
                employee.setName(dto.getName());
                employee.setDepartment(dto.getDepartment());
                return "updated";
            }
        }
        return "not found";
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        employees.removeIf(employee -> employee.getId().equals(id));
        return "deleted";
    }

}
