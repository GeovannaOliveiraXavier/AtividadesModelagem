public class TesteQuestao1 {
    public static void main(String[] args) {
        CPF a = new CPF("123.456.789-09");
        CPF b = new CPF("12345678909");
        System.out.println("CPF a: " + a);
        System.out.println("a.equals(b)? " + a.equals(b)); // true, mesmo valor

        try {
            new CPF("1234567");
        } catch (IllegalArgumentException e) {
            System.out.println("Erro esperado: " + e.getMessage());
        }

        CpfRecord r1 = new CpfRecord("123.456.789-09");
        CpfRecord r2 = new CpfRecord("12345678909");
        System.out.println("Record: " + r1);
        System.out.println("r1.equals(r2)? " + r1.equals(r2));

        try {
            new CpfRecord("1234567890a");
        } catch (IllegalArgumentException e) {
            System.out.println("Erro esperado (record): " + e.getMessage());
        }
    }
}
