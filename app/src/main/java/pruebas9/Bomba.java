package pruebas9;

public class Bomba extends Elemento{
    private int radio;

  public Bomba(Escenario escenario, Posicion posicion,int radio) {
        super(posicion, escenario);
        this.radio = radio;
    }

    public void detonar() {
        System.out.println("Bomba destruida");
        escenario.destruirElementos(this.posicion, this.radio);
       
    }

   

    
}
