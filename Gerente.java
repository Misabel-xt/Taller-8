
// Clase Gerente que hereda de Empleado
public class Gerente extends Empleado {
    private String departamento;

    public Gerente(String nombre, int salario, String departamento) {
        super(nombre, salario);
        this.departamento = departamento;
    }

    // Sobrescritura del método mostrarDetalles
    @Override
    public void mostrarDetalles() {
        System.out.println("Gerente: " + nombre + ", Salario: " + salario +
                           ", Departamento: " + departamento);
    }
}