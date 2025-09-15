
public class ErrorHerencia {
    class A { }
class B { }

// Java no soporta herencia múltiple de clases
class C extends A, B { }
}

class Base {
    private String secreto = "dato privado";
}

class Derivada extends Base {
    public void mostrar() {
        //'secreto' tiene acceso privado en Base
         System.out.println(secreto);
    }
}