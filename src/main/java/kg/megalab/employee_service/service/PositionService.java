package kg.megalab.employee_service.service;

import kg.megalab.employee_service.model.Position;
import kg.megalab.employee_service.model.dto.PositionCreateDto;
import kg.megalab.employee_service.model.dto.PositionDto;

public interface PositionService {

    PositionDto save(PositionCreateDto positionCreateDto);

    Position findById(Long positionId);
}
