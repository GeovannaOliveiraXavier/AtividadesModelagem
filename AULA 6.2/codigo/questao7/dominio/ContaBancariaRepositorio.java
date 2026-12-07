package dominio;

import java.util.List;
import java.util.Optional;

// Interface fica no domínio e usa a linguagem do negócio
// não aparece nada de Hibernate, SQL ou EntityManager aqui
public interface ContaBancariaRepositorio {

    void adicionar(ContaBancaria conta);

    void atualizar(ContaBancaria conta);

    Optional<ContaBancaria> buscarPorNumero(String numero);

    List<ContaBancaria> buscarComSaldoNegativo();
}
