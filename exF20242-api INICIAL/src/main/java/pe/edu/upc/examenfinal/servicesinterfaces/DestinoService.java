package pe.edu.upc.examenfinal.servicesinterfaces;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import pe.edu.upc.examenfinal.entities.Destino;
import pe.edu.upc.examenfinal.repositories.DestinoRepository;

import java.util.List;

@Service
public class DestinoService {
    private final DestinoRepository destinoRepository;

    public DestinoService(DestinoRepository destinoRepository) {
        this.destinoRepository = destinoRepository;
    }

    public List<Destino> findAll() {
        return destinoRepository.findAll();
    }

    public Destino create(Destino destino) {
        return destinoRepository.save(destino);
    }

    public Destino update(Long id, Destino destino) {
        Destino buscado = destinoRepository.findById(id).orElse(null);
        if (buscado != null) {
            new ModelMapper().map(destino, buscado);
            return destinoRepository.save(buscado);
        }
        return null;
    }
}
