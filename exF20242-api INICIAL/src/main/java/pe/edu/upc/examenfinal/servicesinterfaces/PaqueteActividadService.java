package pe.edu.upc.examenfinal.servicesinterfaces;

import org.springframework.stereotype.Service;
import pe.edu.upc.examenfinal.dtos.PaqueteActividadDTO;
import pe.edu.upc.examenfinal.entities.PaqueteActividad;
import pe.edu.upc.examenfinal.repositories.PaqueteActividadRepository;

import java.util.List;

@Service
public class PaqueteActividadService {

    private final PaqueteActividadRepository repository;

    public PaqueteActividadService(PaqueteActividadRepository repository) {
        this.repository = repository;
    }

    public List<PaqueteActividad> findAll() {
        return repository.findAll();
    }

    public PaqueteActividad create(PaqueteActividadDTO dto) {
        PaqueteActividad p = new PaqueteActividad();
        p.setNombre(dto.getNombre());
        p.setPrecio(dto.getPrecio());
        return repository.save(p);
    }

    public PaqueteActividad update(Long id, PaqueteActividadDTO dto) {
        PaqueteActividad p = repository.findById(id).orElse(null);
        if (p != null) {
            p.setNombre(dto.getNombre());
            p.setPrecio(dto.getPrecio());
            return repository.save(p);
        }
        return null;
    }
}