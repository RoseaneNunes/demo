package UEPB.demo.dto;

import java.time.LocalDateTime;

public record cadastroReservaDTO( LocalDateTime horaInicio,  LocalDateTime horaFim, String nomeSala, String matricula) {

}
