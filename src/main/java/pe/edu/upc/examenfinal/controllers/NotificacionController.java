package pe.edu.upc.examenfinal.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.upc.examenfinal.dtos.NotificacionDTO;
import pe.edu.upc.examenfinal.servicesinterfaces.NotificacionService;

import java.util.List;

@RestController
@RequestMapping("/notificacion")
@CrossOrigin
public class NotificacionController {

    private final NotificacionService notificacionService;

    public NotificacionController(NotificacionService notificacionService) {
        this.notificacionService = notificacionService;
    }

    @GetMapping
    public ResponseEntity<List<NotificacionDTO>> findAll() {
        return new ResponseEntity<>(notificacionService.findAllDTO(), HttpStatus.OK);
    }

    @PostMapping("/inserta")
    public ResponseEntity<NotificacionDTO> create(@RequestBody NotificacionDTO dto) {
        return new ResponseEntity<>(notificacionService.create(dto), HttpStatus.CREATED);
    }

    @PutMapping("/modifica/{id}")
    public ResponseEntity<NotificacionDTO> update(@PathVariable Long id, @RequestBody NotificacionDTO dto) {
        NotificacionDTO updated = notificacionService.update(id, dto);
        if(updated == null) return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        return new ResponseEntity<>(updated, HttpStatus.OK);
    }
}