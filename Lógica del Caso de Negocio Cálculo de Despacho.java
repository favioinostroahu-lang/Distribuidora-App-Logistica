
public double calcularEnvio(double totalCompra, double distanciaKm) {
    if (totalCompra >= 50000 && distanciaKm <= 20) {
        return 0; // Gratis
    } else if (totalCompra >= 25000 && totalCompra <= 49999) {
        return distanciaKm * 150;
    } else {
        return distanciaKm * 300;
    }
}