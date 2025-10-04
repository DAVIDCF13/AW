package pe.edu.upc.examenfinal.servicesinterfaces;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import pe.edu.upc.examenfinal.entities.ProveedorServicio;
import pe.edu.upc.examenfinal.repositories.ProveedorServicioRepository;

import java.util.List;

@Service
public class ProveedorServicioService {
    private final ProveedorServicioRepository proveedorServicioRepository;

    public ProveedorServicioService(ProveedorServicioRepository proveedorServicioRepository) {
        this.proveedorServicioRepository = proveedorServicioRepository;
    }

    public List<ProveedorServicio> findAll() {
        return proveedorServicioRepository.findAll();
    }

    public ProveedorServicio create(ProveedorServicio proveedor) {
        return proveedorServicioRepository.save(proveedor);
    }

    public ProveedorServicio update(Long id, ProveedorServicio proveedor) {
        ProveedorServicio buscado = proveedorServicioRepository.findById(id).orElse(null);
        if (buscado != null) {
            new ModelMapper().map(proveedor, buscado);
            return proveedorServicioRepository.save(buscado);
        }
        return null;
    }
}
