package kg.megalab.employee_service.service.impl;

import kg.megalab.employee_service.model.Employee;
import kg.megalab.employee_service.model.Position;
import kg.megalab.employee_service.model.dto.EmployeeCreateDto;
import kg.megalab.employee_service.model.dto.EmployeeDto;
import kg.megalab.employee_service.model.dto.PositionDto;
import kg.megalab.employee_service.repo.EmployeeRepo;
import kg.megalab.employee_service.service.EmployeeService;
import kg.megalab.employee_service.service.PositionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeRepo employeeRepo;
    @Autowired
    private PositionService positionService;

    @Override
    public EmployeeDto save(EmployeeCreateDto employeeCreateDto) {
        Employee employee = new Employee();
        employee.setFirstName(employeeCreateDto.getFirstName());
        employee.setLastName(employeeCreateDto.getLastName());
        employee.setSalary(employeeCreateDto.getSalary());

        Position position = positionService.findById(employeeCreateDto.getPositionId());

        if (employeeCreateDto.getSalary() > position.getMaxSalary())
            throw new RuntimeException("Оклад не может превышать максимальный оклад по позиции!");

        employee.setPosition(position);

        employee = employeeRepo.save(employee);

        return toEmployeeDto(employee);
    }

    @Override
    public List<EmployeeDto> findAll() {
        return employeeRepo
                .findAll()
                .stream()
                .map(this::toEmployeeDto)
                .toList();
    }

    private EmployeeDto toEmployeeDto(Employee employee){
        EmployeeDto employeeDto = new EmployeeDto();
        employeeDto.setId(employee.getId());
        employeeDto.setFirstName(employee.getFirstName());
        employeeDto.setLastName(employee.getLastName());
        employeeDto.setSalary(employee.getSalary());
        PositionDto positionDto = new PositionDto();
        positionDto.setId(employee.getPosition().getId());
        positionDto.setName(employee.getPosition().getName());
        positionDto.setMaxSalary(employee.getPosition().getMaxSalary());
        employeeDto.setPosition(positionDto);
        return employeeDto;
    }
}
