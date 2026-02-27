package UEPB.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import UEPB.demo.model.Reserva;
import UEPB.demo.service.ReservaService;


@RestController
@RequestMapping("api/reservas")
@CrossOrigin(origins = "http://localhost:3000")
public class ReservaController {
    @Autowired
    private ReservaService reserva;
    
    @GetMapping
    public ResponseEntity<List<Reserva>> listarReservasFiltradas(@RequestParam( required = false ) String matricula , @RequestParam( required=false ) String nomeSala){
        List<Reserva> reservas;
        if(matricula != null){
            reservas = reserva.listarReservasUsuario(matricula);   
            return ResponseEntity.ok(reservas);     
        }
        if( nomeSala != null){
            reservas = reserva.listarReservasSala(nomeSala);
            return ResponseEntity.ok(reservas);
        }

        return ResponseEntity.ok(reserva.listarTodasReservas());
    
       
    }
    
}
