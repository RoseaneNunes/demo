package UEPB.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import UEPB.demo.dto.cadastroReservaDTO;
import UEPB.demo.model.Reserva;
import UEPB.demo.model.Sala;
import UEPB.demo.model.Usuario;
import UEPB.demo.repository.ReservaRepository;
import UEPB.demo.repository.salaRepository;
import UEPB.demo.repository.usuarioRepository;

@Service
public class ReservaService {
    @Autowired
    private ReservaRepository reserva ;
    @Autowired
    private usuarioRepository usuario;
     @Autowired
    private salaRepository sala;

    public List<Reserva> listarReservasUsuario(String matricula){ 
        Long id = usuario.findByMatricula(matricula).map(Usuario::getId).orElseThrow(() -> new RuntimeException("Usuário não encontrado!"));
        return reserva.findByUsuarioId(id);
    } 

    public List<Reserva> listarReservasSala(String nome){
        Long id = sala.findBynome(nome).map(Sala::getId).orElseThrow(() -> new RuntimeException("Usuário não encontrado!"));
        return reserva.findBySalaId(id);

    }

    public List<Reserva> listarTodasReservas(){
        return reserva.findAll();
    }

    public Reserva salvarNovaReserva(cadastroReservaDTO dto){
        Usuario responsavel = usuario.findByMatricula(dto.matricula()).orElseThrow(() -> new RuntimeException("Usuário não encontrado!"));

        Sala salaReservada = sala.findBynome(dto.nomeSala()).orElseThrow(() -> new RuntimeException("Sala não encontrado!"));

        Reserva novaReserva = new Reserva(dto.horaInicio(), dto.horaFim(), responsavel, salaReservada);
        return reserva.save(novaReserva);

    }


}
