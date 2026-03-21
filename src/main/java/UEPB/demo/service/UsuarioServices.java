package UEPB.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import UEPB.demo.repository.usuarioRepository;

@Service
public class UsuarioServices {
     
    @Autowired
    private usuarioRepository usuario;


    public String Logar(String matricula, String senha){
        return usuario.findByMatricula(matricula).map(usuarioEncontrado -> {
            if(usuarioEncontrado.getSenha().equals(senha)){
                return "Sucesso";
            }
            return "Senha Inválida";
        })
        .orElse("Usuário não existe");
    }


}
