package pruebas10;

public class Extraterrestre extends Personaje implements Destruible{


    public Extraterrestre(String nombre, Escenario escenario, Posicion posicion) {
        super(nombre, posicion, escenario);
    }

    @Override
    public String destruir() {
        return  nombre + " destruido.";
    }

}
