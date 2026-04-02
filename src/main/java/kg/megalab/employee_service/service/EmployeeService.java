package kg.megalab.employee_service.service;

import kg.megalab.employee_service.model.Employee;
import kg.megalab.employee_service.model.dto.EmployeeCreateDto;

public interface EmployeeService {
    Employee save(EmployeeCreateDto employeeCreateDto);
}
