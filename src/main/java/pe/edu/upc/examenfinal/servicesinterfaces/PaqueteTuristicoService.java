package pe.edu.upc.examenfinal.servicesinterfaces;

import org.springframework.stereotype.Service;
import pe.edu.upc.examenfinal.dtos.PaqueteTuristicoDTO;
import pe.edu.upc.examenfinal.entities.PaqueteTuristico;
import pe.edu.upc.examenfinal.repositories.PaqueteTuristicoRepository;

import java.util.List;

@Service
public class PaqueteTuristicoService {

    private final PaqueteTuristicoRepository repository;

    public PaqueteTuristicoService(PaqueteTuristicoRepository repository) {
        this.repository = repository;
    }

    public List<PaqueteTuristico> findAll() {
        return repository.findAll();
    }

    public PaqueteTuristico create(PaqueteTuristicoDTO dto) {
        PaqueteTuristico p = new PaqueteTuristico();
        p.setNombre(dto.getNombre());
        p.setPrecio(dto.getPrecio());
        return repository.save(p);
    }

    public PaqueteTuristico update(Long id, PaqueteTuristicoDTO dto) {
        PaqueteTuristico p = repository.findById(id).orElse(null);
        if (p != null) {
            p.setNombre(dto.getNombre());
            p.setPrecio(dto.getPrecio());
            return repository.save(p);
        }
        return null;
    }
}