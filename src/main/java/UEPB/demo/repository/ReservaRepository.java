package UEPB.demo.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import UEPB.demo.model.Reserva;


public interface ReservaRepository extends JpaRepository<Reserva, Long> {
List<Reserva> findByUsuarioId(Long usuarioId);
List<Reserva> findBySalaId(Long salaId);

boolean existsBySalaIdAndHoraInicioBeforeAndHoraFinalAfter(
        Long salaId, 
        LocalDateTime agoraInicio, 
        LocalDateTime agoraFim
    );
}

