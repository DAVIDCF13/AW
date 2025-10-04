package pe.edu.upc.examenfinal.servicesinterfaces;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import pe.edu.upc.examenfinal.entities.Promocion;
import pe.edu.upc.examenfinal.repositories.PromocionRepository;

import java.util.List;

@Service
public class PromocionService {
    private final PromocionRepository promocionRepository;

    public PromocionService(PromocionRepository promocionRepository) {
        this.promocionRepository = promocionRepository;
    }

    public List<Promocion> findAll() {
        return promocionRepository.findAll();
    }

    public Promocion create(Promocion promocion) {
        return promocionRepository.save(promocion);
    }

    public Promocion update(Long id, Promocion promocion) {
        Promocion buscado = promocionRepository.findById(id).orElse(null);
        if (buscado != null) {
            new ModelMapper().map(promocion, buscado);
            return promocionRepository.save(buscado);
        }
        return null;
    }
}
