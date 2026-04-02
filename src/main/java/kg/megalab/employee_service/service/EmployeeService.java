package kg.megalab.employee_service.service;

import kg.megalab.employee_service.model.dto.EmployeeCreateDto;
import kg.megalab.employee_service.model.dto.EmployeeDto;

import java.util.List;

public interface EmployeeService {
    EmployeeDto save(EmployeeCreateDto employeeCreateDto);

    List<EmployeeDto> findAll();
}
