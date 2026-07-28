package repository;

import jakarta.persistence.LockModeType;
import model.Conta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ContaRepo extends JpaRepository<Conta, Long> {
    public Double findSaldoById(Long id);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    public Optional<Conta> findById(Long id);
}
