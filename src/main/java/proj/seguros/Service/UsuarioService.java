package proj.seguros.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import proj.seguros.model.UsuarioModel;
import proj.seguros.repositorio.UsuarioRepositorio;

import java.nio.file.attribute.UserPrincipalNotFoundException;
import java.util.List;
import java.util.UUID;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepositorio repositorio;

    public UsuarioModel Salvar(UsuarioModel usuario){
        if(repositorio.existsByEmail(usuario.getEmail())){
            throw new RuntimeException("Email já cadastrado");
        }

        return repositorio.save(usuario);
    }

    public List<UsuarioModel> listar(){
        return  repositorio.findAll();
    }

    public UsuarioModel buscarPorId(UUID id) {
        return repositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));
    }

    public UsuarioModel AtualzarUsuario(UUID id, UsuarioModel dados){
        UsuarioModel usuario = buscarPorId(id);

        usuario.setNome(dados.getNome());
        usuario.setEmail(dados.getEmail());
        usuario.setSenha(dados.getSenha());
        usuario.setSeguro(dados.getSeguro());
        usuario.setPlaca(dados.getPlaca());

        return repositorio.save(usuario);

    }

    public void deletar (UUID id){
        repositorio.deleteById(id);
    }
}
