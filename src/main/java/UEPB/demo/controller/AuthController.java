package UEPB.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import UEPB.demo.dto.LoginDTO;
import UEPB.demo.service.UsuarioServices;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:3000")
public class AuthController {

    @Autowired
    private UsuarioServices usuario;

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginDTO dados) {
        String resultado = usuario.Logar(dados.matricula(), dados.senha());
        
        if (resultado.equals("Sucesso")) {
            return ResponseEntity.ok("Login realizado!");
        } else {
            return ResponseEntity.status(401).body(resultado);
        }
    }

    
}
