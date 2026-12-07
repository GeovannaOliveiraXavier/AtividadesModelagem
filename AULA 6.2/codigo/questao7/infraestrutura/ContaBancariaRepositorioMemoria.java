package infraestrutura;

import dominio.ContaBancaria;
import dominio.ContaBancariaRepositorio;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

// Outra implementação, em memória, usada no teste sem precisar de banco.
// Mostra que o domínio não muda quando troca o mecanismo de persistência
public class ContaBancariaRepositorioMemoria implements ContaBancariaRepositorio {

    private final Map<String, ContaBancaria> contas = new LinkedHashMap<>();

    @Override
    public void adicionar(ContaBancaria conta) {
        if (contas.containsKey(conta.getNumero())) {
            throw new IllegalStateException("Conta já cadastrada");
        }
        contas.put(conta.getNumero(), conta);
    }

    @Override
    public void atualizar(ContaBancaria conta) {
        contas.put(conta.getNumero(), conta);
    }

    @Override
    public Optional<ContaBancaria> buscarPorNumero(String numero) {
        return Optional.ofNullable(contas.get(numero));
    }

    @Override
    public List<ContaBancaria> buscarComSaldoNegativo() {
        return contas.values().stream()
                .filter(ContaBancaria::estaNegativa)
                .sorted(Comparator.comparing(ContaBancaria::getSaldo))
                .toList();
    }
}
