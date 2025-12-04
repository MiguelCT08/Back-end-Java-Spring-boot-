package proj.seguros.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import proj.seguros.model.UsuarioModel;

import java.util.UUID;

public interface UsuarioRepositorio extends JpaRepository<UsuarioModel, UUID> {

    boolean existsByEmail( String email);
}
