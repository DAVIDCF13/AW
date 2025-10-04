package pe.edu.upc.examenfinal.servicesinterfaces;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pe.edu.upc.examenfinal.entities.Rol;
import pe.edu.upc.examenfinal.repositories.RolRepository;

import java.util.List;

@Service
public class RolService {

    @Autowired
    private RolRepository rolRepository;

    public Rol create(Rol rol) {
        return rolRepository.save(rol);
    }

    public List<Rol> findAll() {
        return rolRepository.findAll();
    }

    public Rol getById(Long id) {
        return rolRepository.findById(id).orElse(null);
    }

    public Rol update(Long id, Rol rolDetails) {
        Rol rol = rolRepository.findById(id).orElse(null);
        if (rol != null) {
            rol.setNombre(rolDetails.getNombre());
            rol = rolRepository.save(rol);
        }
        return rol;
    }

    public void delete(Long id) {
        rolRepository.deleteById(id);
    }
}