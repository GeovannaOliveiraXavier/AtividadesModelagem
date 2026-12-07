import dominio.ContaBancaria;
import dominio.ContaBancariaRepositorio;
import infraestrutura.ContaBancariaRepositorioMemoria;

import java.math.BigDecimal;

public class TesteQuestao7 {
    public static void main(String[] args) {
        // trocando por new ContaBancariaRepositorioHibernate(em) o resto do código fica igual
        ContaBancariaRepositorio repo = new ContaBancariaRepositorioMemoria();

        ContaBancaria c1 = new ContaBancaria("0001-1", "11111111111", new BigDecimal("500"));
        ContaBancaria c2 = new ContaBancaria("0002-2", "22222222222", new BigDecimal("1000"));
        ContaBancaria c3 = new ContaBancaria("0003-3", "33333333333", new BigDecimal("200"));
        repo.adicionar(c1);
        repo.adicionar(c2);
        repo.adicionar(c3);

        c1.depositar(new BigDecimal("100"));
        c1.sacar(new BigDecimal("350"));   // fica -250
        c2.sacar(new BigDecimal("800"));   // fica -800
        c3.depositar(new BigDecimal("50")); // fica 50
        repo.atualizar(c1);
        repo.atualizar(c2);
        repo.atualizar(c3);

        System.out.println("Contas com saldo negativo:");
        repo.buscarComSaldoNegativo().forEach(c -> System.out.println("  " + c));
        System.out.println("Busca por número: " + repo.buscarPorNumero("0003-3").orElseThrow());
    }
}
