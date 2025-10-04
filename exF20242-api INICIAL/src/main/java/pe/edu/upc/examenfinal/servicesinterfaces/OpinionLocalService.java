package pe.edu.upc.examenfinal.servicesinterfaces;

import org.springframework.stereotype.Service;
import pe.edu.upc.examenfinal.dtos.OpinionLocalDTO;
import pe.edu.upc.examenfinal.entities.OpinionLocal;
import pe.edu.upc.examenfinal.repositories.OpinionLocalRepository;
import pe.edu.upc.examenfinal.repositories.ProductoLocalRepository;
import pe.edu.upc.examenfinal.repositories.UsuarioRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class OpinionLocalService {
    private final OpinionLocalRepository opinionLocalRepository;
    private final UsuarioRepository usuarioRepository;
    private final ProductoLocalRepository productoLocalRepository;

    public OpinionLocalService(OpinionLocalRepository opinionLocalRepository,
                               UsuarioRepository usuarioRepository,
                               ProductoLocalRepository productoLocalRepository) {
        this.opinionLocalRepository = opinionLocalRepository;
        this.usuarioRepository = usuarioRepository;
        this.productoLocalRepository = productoLocalRepository;
    }

    public List<OpinionLocalDTO> findAll() {
        return opinionLocalRepository.findAll().stream().map(op -> {
            OpinionLocalDTO dto = new OpinionLocalDTO();
            dto.setId(op.getId());
            dto.setComentario(op.getComentario());
            dto.setCalificacion(op.getCalificacion());
            dto.setUsuarioId(op.getUsuario().getId());
            dto.setProductoLocalId(op.getProductoLocal().getId());
            return dto;
        }).collect(Collectors.toList());
    }

    public OpinionLocal create(OpinionLocalDTO dto) {
        OpinionLocal op = new OpinionLocal();
        op.setComentario(dto.getComentario());
        op.setCalificacion(dto.getCalificacion());
        op.setUsuario(usuarioRepository.findById(dto.getUsuarioId()).orElse(null));
        op.setProductoLocal(productoLocalRepository.findById(dto.getProductoLocalId()).orElse(null));
        return opinionLocalRepository.save(op);
    }

    public OpinionLocal update(Long id, OpinionLocalDTO dto) {
        OpinionLocal op = opinionLocalRepository.findById(id).orElse(null);
        if (op != null) {
            op.setComentario(dto.getComentario());
            op.setCalificacion(dto.getCalificacion());
            op.setUsuario(usuarioRepository.findById(dto.getUsuarioId()).orElse(null));
            op.setProductoLocal(productoLocalRepository.findById(dto.getProductoLocalId()).orElse(null));
            return opinionLocalRepository.save(op);
        }
        return null;
    }
}