package UEPB.demo.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import UEPB.demo.model.Sala;

public interface salaRepository extends  JpaRepository<Sala, Long> {
  Optional<Sala> findBynome(String nome);
  
}
