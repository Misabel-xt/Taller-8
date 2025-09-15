
public class Main {
    
    public static void main(String[] args) {
        //--EJERCICIO 1--
        Vehiculo v = new Vehiculo("Toyota", 180);
        v.mostrarInformacion();

        Coche c = new Coche("Ford", 220, 4);
        c.mostrarInformacion();
         
        //--EJERCICIO 2--
        Persona p = new Persona("Carlos", 30);
        p.mostrarDetalles();

        Estudiante e = new Estudiante("Ana", 20, "11B192");
        e.mostrarDetalles();
        
        //--EJERCICIO 3--
        Empleado E = new Empleado("Luis", 1300000);
        E.mostrarDetalles();

        Gerente g = new Gerente("Marta", 50000000, "Recursos Humanos");
        g.mostrarDetalles();
        
        //--EJERCICIO 4--
        
    }
}
        
    
        
    
    