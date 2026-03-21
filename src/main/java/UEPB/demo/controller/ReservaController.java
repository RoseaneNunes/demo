package UEPB.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import UEPB.demo.dto.cadastroReservaDTO;
import UEPB.demo.model.Reserva;
import UEPB.demo.service.ReservaService;



@RestController
@RequestMapping("api/reservas")
@CrossOrigin(origins = "http://localhost:3000")
public class ReservaController {
    @Autowired
    private ReservaService reserva;
    
    @GetMapping("/buscarPorUsuario")
    public ResponseEntity<List<Reserva>> listarReservasDoUsuario(@RequestParam String matricula ){
        List<Reserva> reservas;
        reservas = reserva.listarReservasUsuario(matricula);   
        return ResponseEntity.ok(reservas);     
       
    }

     @GetMapping("/buscarPorSala")
    public ResponseEntity<List<Reserva>> listarReservasDaSala(@RequestParam String nome ){
        List<Reserva> reservas;
        reservas = reserva.listarReservasUsuario(nome);   
        return ResponseEntity.ok(reservas);     
       
    }

     @GetMapping
    public ResponseEntity<List<Reserva>> listarTodas(){
        List <Reserva> reservas= reserva.listarTodasReservas(); 
        return ResponseEntity.ok(reservas);
    }

    @PostMapping
   public ResponseEntity<Reserva> criarReserva(@RequestBody cadastroReservaDTO dto){
        Reserva reservaSalva = reserva.salvarNovaReserva(dto);
        return ResponseEntity.ok(reservaSalva);
   }

    
}
