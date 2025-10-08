package pe.edu.upc.examenfinal.controllers;

import org.springframework.web.bind.annotation.*;
import pe.edu.upc.examenfinal.entities.Rol;
import pe.edu.upc.examenfinal.servicesinterfaces.RolService;

import java.util.List;


@CrossOrigin
@RestController
@RequestMapping("/rol")
public class RolController {

    private final RolService rolService;

    public RolController(RolService rolService) {
        this.rolService = rolService;
    }

    @GetMapping
    public List<Rol> listAll() {
        return rolService.findAll();
    }

    @PostMapping
    public Rol create(@RequestBody Rol rol) {
        return rolService.create(rol);
    }

    @PutMapping("/{id}")
    public Rol update(@PathVariable Long id, @RequestBody Rol rol) {
        return rolService.update(id, rol);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        rolService.delete(id);
    }
}