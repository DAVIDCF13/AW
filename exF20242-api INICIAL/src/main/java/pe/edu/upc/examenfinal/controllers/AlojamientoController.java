package pe.edu.upc.examenfinal.controllers;

import org.modelmapper.ModelMapper;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import pe.edu.upc.examenfinal.dtos.AlojamientoDTO;
import pe.edu.upc.examenfinal.entities.Alojamiento;
import pe.edu.upc.examenfinal.servicesinterfaces.AlojamientoService;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/alojamiento")
@CrossOrigin
public class AlojamientoController {

    private final AlojamientoService alojamientoService;
    private final ModelMapper modelMapper = new ModelMapper();

    public AlojamientoController(AlojamientoService alojamientoService) {
        this.alojamientoService = alojamientoService;
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('TURISTA', 'LOCAL', 'ADMINISTRADOR')")
    public List<AlojamientoDTO> findAll() {
        return alojamientoService.findAll().stream()
                .map(a -> modelMapper.map(a, AlojamientoDTO.class))
                .toList();
    }

    @PostMapping("/inserta")
    @PreAuthorize("hasAnyRole('LOCAL', 'ADMINISTRADOR')")
    public AlojamientoDTO create(@Valid @RequestBody AlojamientoDTO dto) {
        Alojamiento alojamiento = alojamientoService.create(dto);
        return modelMapper.map(alojamiento, AlojamientoDTO.class);
    }

    @PutMapping("/modifica/{id}")
    @PreAuthorize("hasAnyRole('LOCAL', 'ADMINISTRADOR')")
    public AlojamientoDTO update(@PathVariable Long id, @Valid @RequestBody AlojamientoDTO dto) {
        Alojamiento alojamiento = alojamientoService.update(id, dto);
        return modelMapper.map(alojamiento, AlojamientoDTO.class);
    }
}