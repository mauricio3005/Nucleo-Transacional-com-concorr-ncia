package service;

import Exceptions.ContaNaoEncontradaException;
import Exceptions.SaldoInsuficienteException;
import Exceptions.TransferenciaInvalidaException;
import Exceptions.ValorInvalidoException;
import model.Conta;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import repository.ContaRepo;

@Service
public class TransacaoService {

    private final ContaRepo repo;

    public TransacaoService(ContaRepo repo) {
        this.repo = repo;
    }

    @Transactional
    public void transferir(Long idContaOrigem, Long idContaDestino, Double valor) {
        if (idContaOrigem.equals(idContaDestino)) {
            throw new TransferenciaInvalidaException("Conta de origem e conta de destino não podem ser a mesma");
        }
        if (valor == null || valor <= 0) {
            throw new ValorInvalidoException("O valor da transferência deve ser positivo");
        }

        Long primeiroId = idContaOrigem < idContaDestino ? idContaOrigem : idContaDestino;
        Long segundoId = idContaOrigem < idContaDestino ? idContaDestino : idContaOrigem;

        Conta primeira = repo.findById(primeiroId)
                .orElseThrow(() -> new ContaNaoEncontradaException("Conta " + primeiroId + " não encontrada"));
        Conta segunda = repo.findById(segundoId)
                .orElseThrow(() -> new ContaNaoEncontradaException("Conta " + segundoId + " não encontrada"));

        Conta contaOrigem = primeira.getId().equals(idContaOrigem) ? primeira : segunda;
        Conta contaDestino = primeira.getId().equals(idContaOrigem) ? segunda : primeira;

        if (contaOrigem.getSaldo() < valor) {
            throw new SaldoInsuficienteException("Saldo insuficiente na conta " + contaOrigem.getId());
        }

        contaOrigem.setSaldo(contaOrigem.getSaldo() - valor);
        contaDestino.setSaldo(contaDestino.getSaldo() + valor);

        repo.save(contaOrigem);
        repo.save(contaDestino);
    }
}
