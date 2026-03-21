package UEPB.demo.model;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Sala {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private String bloco;
    private Integer capacidade;
    private String statusSala;
    private String tipo;

 
   
    public void setStatusSala(String Status) {
        statusSala = Status;
    }


    public String getStatusSala() {
        return statusSala;
    }


    public String getBloco() {
        return bloco;
    }


    public String getTipo() {
        return tipo;
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getLocalizacao() {
        return bloco;
    }

    public Integer getCapacidade() {
        return capacidade;
    }


}