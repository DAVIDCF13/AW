package pe.edu.upc.examenfinal.controllers;

import org.springframework.web.bind.annotation.*;
import pe.edu.upc.examenfinal.dtos.ReservaDTO;
import pe.edu.upc.examenfinal.servicesinterfaces.ReservaService;

import java.util.List;

@RestController
@RequestMapping("/reserva")
@CrossOrigin
public class ReservaController {

    private final ReservaService reservaService;

    public ReservaController(ReservaService reservaService) {
        this.reservaService = reservaService;
    }

    @GetMapping
    public List<ReservaDTO> findAll() {
        return reservaService.findAll();
    }

    @PostMapping("/inserta")
    public ReservaDTO create(@RequestBody ReservaDTO dto) {
        return reservaService.create(dto);
    }

    @PutMapping("/modifica/{id}")
    public ReservaDTO update(@PathVariable Long id, @RequestBody ReservaDTO dto) {
        return reservaService.update(id, dto);
    }
}