public class TesteQuestao4 {
    public static void main(String[] args) {
        ItemEstoque caderno = new ItemEstoque("PROD-10", 20, 5);

        caderno.retirar(10); // fica 10, ainda acima do mínimo
        System.out.println("Depois de tirar 10: " + caderno.getQuantidadeAtual() + " | eventos: " + caderno.retirarEventos());

        caderno.retirar(6); // fica 4, cruzou o mínimo
        System.out.println("Depois de tirar 6: " + caderno.getQuantidadeAtual() + " | eventos: " + caderno.retirarEventos());

        caderno.retirar(1); // fica 3, já estava abaixo, não repete
        System.out.println("Depois de tirar 1: " + caderno.getQuantidadeAtual() + " | eventos: " + caderno.retirarEventos());

        caderno.repor(10); // volta para 13
        caderno.retirar(9); // fica 4 de novo, cruzou de novo
        System.out.println("Depois de repor e tirar 9: " + caderno.getQuantidadeAtual() + " | eventos: " + caderno.retirarEventos());

        try {
            new EstoqueAbaixoDoMinimo("PROD-10", 10, 5, null);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro esperado: " + e.getMessage());
        }
    }
}
