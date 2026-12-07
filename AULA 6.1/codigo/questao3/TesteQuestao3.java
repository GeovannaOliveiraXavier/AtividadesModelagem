public class TesteQuestao3 {
    public static void main(String[] args) {
        Temperatura t = new Temperatura(25);
        System.out.println("25°C em Fahrenheit: " + t.toFahrenheit());
        System.out.println("Zero absoluto em F: " + new Temperatura(-273.15).toFahrenheit());
        System.out.println("Iguais? " + t.equals(new Temperatura(25)));
        try {
            new Temperatura(-300);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro esperado: " + e.getMessage());
        }
    }
}
