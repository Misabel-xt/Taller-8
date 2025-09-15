
// Clase Coche que hereda de Vehiculo
public class Coche extends Vehiculo {
    private int numeroDePuertas;

    public Coche(String marca, int velocidadMaxima, int numeroDePuertas) {
        super(marca, velocidadMaxima);
        this.numeroDePuertas = numeroDePuertas;
    }

    // Método sobrescrito para mostrar también número de puertas
    @Override
    public void mostrarInformacion() {
        System.out.println("Coche: " + marca + ", Velocidad Máxima: " + velocidadMaxima +
                           " km/h, Puertas: " + numeroDePuertas);
    }
}