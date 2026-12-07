// Value Object Temperatura, guardada em graus Celsius
public record Temperatura(double celsius) {

    public static final double ZERO_ABSOLUTO = -273.15;

    public Temperatura {
        if (celsius < ZERO_ABSOLUTO) {
            throw new IllegalArgumentException("Temperatura abaixo do zero absoluto: " + celsius + "°C");
        }
    }

    public double toFahrenheit() {
        return celsius * 9 / 5 + 32;
    }

    // não muda o objeto, devolve uma temperatura nova
    public Temperatura somar(double graus) {
        return new Temperatura(celsius + graus);
    }
}
