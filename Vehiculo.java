/*Ejercicio 1: Clase Vehiculo y Clase Coche
1. Define una clase Vehiculo con los atributos marca y velocidadMaxima.
2. Define una clase Coche que herede de Vehiculo y agregue un atributo numeroDePuertas.
3. Define métodos para mostrar la información del vehículo y del coche.
*/
// Clase base Vehiculo
public class Vehiculo {
    protected String marca;
    protected int velocidadMaxima;

    public Vehiculo(String marca, int velocidadMaxima) {
        this.marca = marca;
        this.velocidadMaxima = velocidadMaxima;
    }

    // Método para mostrar información del vehículo
    public void mostrarInformacion() {
        System.out.println("Vehículo: " + marca + ", Velocidad Máxima: " + velocidadMaxima + " km/h");
    }
}