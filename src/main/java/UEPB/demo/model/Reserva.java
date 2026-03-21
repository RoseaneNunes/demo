package UEPB.demo.model;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;


@Entity
public class Reserva {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private LocalDateTime horaInicio;
    private LocalDateTime horaFinal;
    @ManyToOne 
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;
    @ManyToOne
    @JoinColumn(name = "sala_id")
    private Sala sala ;
    
    public long getId() {
        return id;
    }
    public LocalDateTime getHoraInicio() {
        return horaInicio;
    }
    public LocalDateTime getHoraFinal() {
        return horaFinal;
    }
    public Usuario getRequisitante() {
        return usuario;
    }
    public Sala getSalaReservada() {
        return sala;
    }

    public Reserva() {
    }

    public Reserva(LocalDateTime horaInicio, LocalDateTime horaFinal, Usuario usuario, Sala sala) {
        this.horaInicio = horaInicio;
        this.horaFinal = horaFinal;
        this.usuario = usuario;
        this.sala = sala;
    }
  
    

}


