package kg.megalab.employee_service.controller;

import kg.megalab.employee_service.model.Position;
import kg.megalab.employee_service.model.dto.PositionCreateDto;
import kg.megalab.employee_service.model.dto.PositionDto;
import kg.megalab.employee_service.service.PositionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/position")
public class PositionController {

    @Autowired
    private PositionService positionService;

    @PostMapping()
    public ResponseEntity<?> save(@RequestBody PositionCreateDto positionCreateDto){
        PositionDto positionDto = positionService.save(positionCreateDto);
        return ResponseEntity.ok(positionDto);
    }

}
