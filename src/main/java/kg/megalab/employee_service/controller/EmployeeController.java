package kg.megalab.employee_service.controller;

import kg.megalab.employee_service.model.Employee;
import kg.megalab.employee_service.model.dto.EmployeeCreateDto;
import kg.megalab.employee_service.model.dto.EmployeeDto;
import kg.megalab.employee_service.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @PostMapping("")
    public ResponseEntity<?> save(@RequestBody EmployeeCreateDto employeeCreateDto){
        EmployeeDto employee = employeeService.save(employeeCreateDto);
        return ResponseEntity.ok(employee);
    }

    @GetMapping("/all")
    public ResponseEntity<?> getAll(){
        List<EmployeeDto> employees = employeeService.findAll();
        return ResponseEntity.ok(employees);
    }
}
