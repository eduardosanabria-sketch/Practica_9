package pruebas10;

public class Elemento {
    protected Posicion posicion;
    protected Escenario escenario;

    public Elemento(Posicion posicion, Escenario escenario) {
        this.posicion = posicion;
        this.escenario = escenario;
    }

    public Posicion getPosicion() {
        return posicion;
    }
   public void setPosicion(Posicion posicion) {
        this.posicion = posicion;
    }


}
