public class TesteQuestao2 {
    public static void main(String[] args) {
        // Uberlândia e São Paulo (valores aproximados)
        CoordenadaGPS uberlandia = new CoordenadaGPS(-18.9186, -48.2772);
        CoordenadaGPS saoPaulo = new CoordenadaGPS(-23.5505, -46.6333);
        System.out.printf("Distância Uberlândia - São Paulo: %.1f km%n", uberlandia.distanceTo(saoPaulo));
        try {
            new CoordenadaGPS(95, 10);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro esperado: " + e.getMessage());
        }

        Senha s = Senha.criar("minhaSenha123");
        System.out.println("Hash guardado: " + s.getHash());
        System.out.println("Confere senha certa? " + s.confere("minhaSenha123"));
        System.out.println("Confere senha errada? " + s.confere("outraSenha"));
        try {
            Senha.criar("123");
        } catch (IllegalArgumentException e) {
            System.out.println("Erro esperado: " + e.getMessage());
        }

        Email e = new Email("Geovanna_x@ufu.br");
        System.out.println("E-mail: " + e.endereco() + " | usuario=" + e.usuario() + " | dominio=" + e.dominio());
        String[] invalidos = {"geovanna.ufu.br", "geo@", "geo-x@ufu.br", "geo@ufu@br"};
        for (String inv : invalidos) {
            try {
                new Email(inv);
                System.out.println("ERRO: aceitou " + inv);
            } catch (IllegalArgumentException ex) {
                System.out.println("Erro esperado: " + ex.getMessage());
            }
        }
    }
}
