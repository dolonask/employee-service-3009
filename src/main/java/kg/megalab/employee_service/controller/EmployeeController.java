package kg.megalab.employee_service.controller;

import kg.megalab.employee_service.model.Employee;
import kg.megalab.employee_service.model.dto.EmployeeCreateDto;
import kg.megalab.employee_service.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @PostMapping("")
    public ResponseEntity<?> save(@RequestBody EmployeeCreateDto employeeCreateDto){
        Employee employee = employeeService.save(employeeCreateDto);
        return ResponseEntity.ok(employee);


    }
}
