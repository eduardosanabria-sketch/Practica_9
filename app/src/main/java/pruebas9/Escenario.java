package pruebas9;
import java.util.ArrayList;

public class Escenario {
    private String nombre;
    public Elemento[][] campoDeBatalla;

    public Escenario(String nombre){
        this.nombre = nombre;
        this.campoDeBatalla = new Elemento[10][10];
    }
    
    public void agregarElemento(Elemento elemento){
        int renglon = elemento.getPosicion().getRenglon();
        int columna = elemento.getPosicion().getColumna();
        campoDeBatalla[renglon][columna] = elemento;
    }
     
    public void destruirElementos(Posicion p, int radio) {
    ArrayList<Elemento> elemeRange = new ArrayList<>();
    int centroCol = p.getColumna();
    int centroReng = p.getRenglon();
    

    for (int i = centroReng - radio; i <= centroReng + radio; i++) {
        for (int j = centroCol - radio; j <= centroCol + radio; j++) {
            if (i >= 0 && i < campoDeBatalla.length && j >= 0 && j < campoDeBatalla[0].length) {
                if (campoDeBatalla[i][j] != null) {
                        elemeRange.add(campoDeBatalla[i][j]);
                 }
            }
        }
    }
        
    for (Elemento elemento : elemeRange) {
        if (elemento instanceof Destruible) {
            Destruible d = (Destruible) elemento;
            System.out.println(d.destruir());

            Posicion posDestruido = elemento.getPosicion();
            campoDeBatalla[posDestruido.getRenglon()][posDestruido.getColumna()] = null;
        }
    }
}

 public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < campoDeBatalla.length; i++) {
            for (int j = 0; j < campoDeBatalla[i].length; j++) {
                Elemento e = campoDeBatalla[i][j];
                char caracter = '*'; 
                if (e != null) {
                    if (e instanceof Terricola) {
                        caracter = 'T';
                    } else if (e instanceof Extraterrestre) {
                        caracter = 'E';
                    } else if (e instanceof Roca) {
                        caracter = 'R';
                    } else if (e instanceof Bomba) {
                        caracter = 'B';
                    }
                }
                sb.append(caracter).append(" ");
            }
            sb.append("\n");
        }
        return sb.toString();
    }
   
}