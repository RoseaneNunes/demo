package UEPB.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import UEPB.demo.model.Sala;
import UEPB.demo.repository.salaRepository;


@Service
public class SalaServices {

    @Autowired
    private salaRepository sala;

    public List<Sala> listarSalas(){
        return sala.findAll();
    }

   
}
