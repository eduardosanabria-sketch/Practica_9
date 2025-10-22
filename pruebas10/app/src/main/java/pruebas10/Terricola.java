package pruebas10;

public class Terricola extends Personaje implements Destruible{


    public Terricola(String nombre,  Escenario escenario, Posicion posicion) {
        super(nombre, posicion, escenario);
    }

    @Override
    public String destruir() {
        return  nombre + " destruido.";
    }

}
