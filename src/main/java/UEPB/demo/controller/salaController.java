package UEPB.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import UEPB.demo.model.Sala;
import UEPB.demo.service.SalaServices;

@RestController
@RequestMapping("api/salas")
@CrossOrigin(origins = "http://localhost:3000")
public class salaController {
    @Autowired
    private SalaServices sala;

    @GetMapping
    public ResponseEntity<List<Sala>> listar(){
        List <Sala> salas= sala.listarSalas(); 
        return ResponseEntity.ok(salas);
    }

    
}
