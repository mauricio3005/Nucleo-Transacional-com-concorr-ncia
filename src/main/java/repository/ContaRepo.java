package repository;

import model.Conta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ContaRepo extends JpaRepository<Conta, Long> {
    public Double findSaldoById(Long id);
}
