package kg.megalab.employee_service.service.impl;

import kg.megalab.employee_service.exception.NoPositionFound;
import kg.megalab.employee_service.model.Position;
import kg.megalab.employee_service.model.dto.PositionCreateDto;
import kg.megalab.employee_service.model.dto.PositionDto;
import kg.megalab.employee_service.repo.PositionRepo;
import kg.megalab.employee_service.service.PositionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PositionServiceImpl implements PositionService {

    @Autowired
    private PositionRepo positionRepo;

    @Override
    public PositionDto save(PositionCreateDto positionCreateDto) {
        Position position = new Position();
        position.setName(positionCreateDto.getName());
        position.setMaxSalary(positionCreateDto.getMaxSalary());

        position = positionRepo.save(position);

        PositionDto positionDto = new PositionDto();
        positionDto.setId(position.getId());
        positionDto.setName(position.getName());
        positionDto.setMaxSalary(position.getMaxSalary());

        return positionDto;
    }

    @Override
    public Position findById(Long positionId) {
        return positionRepo.findById(positionId).orElseThrow(() -> new NoPositionFound("Position not found. ID = " + positionId));
    }
}
