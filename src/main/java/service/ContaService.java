package service;

import model.Conta;
import org.springframework.stereotype.Service;
import repository.ContaRepo;

import java.util.Optional;


@Service
public class ContaService {

    private final ContaRepo repo;

    public ContaService(ContaRepo repo){
        this.repo = repo;
    }

    public Optional<Conta> getConta(Long id){
        return repo.findById(id);
    }

    public Double getSaldoById(Long id){
        return repo.findSaldoById(id);
    }

}
