
package pruebas10;

public class Bomba extends Elemento implements Destruible {
    private int radio;

  public Bomba(Escenario escenario, Posicion posicion,int radio) {
        super(posicion, escenario);
        this.radio = radio;
    }

    public void detonar() {
        System.out.println("Bomba destruida");
        escenario.destruirElementos(this.posicion, this.radio);
       
    }

    public int getRadio() {
        return radio;
    }

     @Override
    public String destruir() {
        return "Bomba  destruida.";
    }

    @Override
    public String toString() {
        return "Bomba en (" + posicion.getRenglon() + "," + posicion.getColumna() + ") con radio " + radio;
    }

   

    
}
