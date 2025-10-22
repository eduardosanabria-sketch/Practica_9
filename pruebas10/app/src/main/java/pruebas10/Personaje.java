package pruebas10;

public class Personaje extends Elemento{
    protected String nombre;
    protected int puntosDeVida;

    public Personaje(String nombre,  Posicion posicion, Escenario escenario) {
        super(posicion, escenario);
        this.nombre = nombre;
      
    }
    public String getNombre() {
        return nombre;
    }   
}
