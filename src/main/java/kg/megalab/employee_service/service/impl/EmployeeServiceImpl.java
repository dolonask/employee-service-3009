package kg.megalab.employee_service.service.impl;

import kg.megalab.employee_service.model.Employee;
import kg.megalab.employee_service.model.Position;
import kg.megalab.employee_service.model.dto.EmployeeCreateDto;
import kg.megalab.employee_service.repo.EmployeeRepo;
import kg.megalab.employee_service.service.EmployeeService;
import kg.megalab.employee_service.service.PositionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeRepo employeeRepo;
    @Autowired
    private PositionService positionService;

    @Override
    public Employee save(EmployeeCreateDto employeeCreateDto) {
        Employee employee = new Employee();
        employee.setFirstName(employeeCreateDto.getFirstName());
        employee.setLastName(employeeCreateDto.getLastName());
        employee.setSalary(employeeCreateDto.getSalary());

        Position position = positionService.findById(employeeCreateDto.getPositionId());

        if (employeeCreateDto.getSalary() > position.getMaxSalary())
            throw new RuntimeException("Оклад не может превышать максимальный оклад по позиции!");

        employee.setPosition(position);

        employee = employeeRepo.save(employee);

        return employee;
    }
}
