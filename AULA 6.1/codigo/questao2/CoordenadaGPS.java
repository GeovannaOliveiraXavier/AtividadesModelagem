// Value Object de coordenada (latitude e longitude em graus)
public record CoordenadaGPS(double latitude, double longitude) {

    private static final double RAIO_TERRA_KM = 6371.0;

    public CoordenadaGPS {
        if (latitude < -90 || latitude > 90) {
            throw new IllegalArgumentException("Latitude deve estar entre -90 e +90: " + latitude);
        }
        // longitude vai de -180 (oeste) a +180 (leste)
        if (longitude < -180 || longitude > 180) {
            throw new IllegalArgumentException("Longitude deve estar entre -180 e +180: " + longitude);
        }
    }

    // distância em km pela fórmula de Haversine (considera a Terra como esfera)
    public double distanceTo(CoordenadaGPS outra) {
        double lat1 = Math.toRadians(latitude);
        double lat2 = Math.toRadians(outra.latitude);
        double difLat = Math.toRadians(outra.latitude - latitude);
        double difLon = Math.toRadians(outra.longitude - longitude);

        double a = Math.sin(difLat / 2) * Math.sin(difLat / 2)
                + Math.cos(lat1) * Math.cos(lat2) * Math.sin(difLon / 2) * Math.sin(difLon / 2);
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        return RAIO_TERRA_KM * c;
    }
}
