package pruebas10;

import java.util.ArrayList;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.lang.reflect.Array;
public class Escenario {
    private String nombre;
    private Elemento[][] campoDeBatalla;
    private ArrayList<Elemento> elementos;

    public Escenario(String nombre){
        this.nombre = nombre;
        this.campoDeBatalla = new Elemento[10][10];
        this.elementos = new ArrayList<>();
    }
    
    public void agregarElemento(Elemento elemento){
        int renglon = elemento.getPosicion().getRenglon();
        int columna = elemento.getPosicion().getColumna();
        campoDeBatalla[renglon][columna] = elemento;
        this.elementos.add(elemento);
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
            elementos.remove(elemento);
        }
    }
}
 
 public ArrayList<Bomba> getBombas() {
        ArrayList<Bomba> bombas = new ArrayList<>();
        for(Elemento e : elementos) {
            if (e instanceof Bomba) {
                bombas.add((Bomba)e);
            }
        }
        return bombas;
    }

 public void cargarConfiguracion(String nombreArchivo) {
        try (BufferedReader br = new BufferedReader(new FileReader(nombreArchivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] partes = linea.split(" ");
                String tipo = partes[0];
                int renglon = Integer.parseInt(partes[1]);
                int columna = Integer.parseInt(partes[2]);
                Posicion posicion = new Posicion(renglon, columna);

                switch (tipo) {
                    case "Terricola":
                        agregarElemento(new Terricola(nombre,this, posicion));
                        break;
                    case "Extraterrestre":
                        agregarElemento(new Extraterrestre(nombre,this, posicion));
                        break;
                    case "Roca":
                        agregarElemento(new Roca(this, posicion));
                        break;
                    case "Bomba":
                        int radio = Integer.parseInt(partes[3]);
                        agregarElemento(new Bomba(this, posicion, radio));
                        break;
                }
            }
        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
    }

    public void guardarConfiguracion(String nombreArchivo) {
        try (PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(nombreArchivo)))) {
            for (Elemento e : elementos) {
                Posicion pos = e.getPosicion();
                String line = "";
                if (e instanceof Terricola) {
                    line = "Terricola"  + " "+pos.getRenglon() + " "+pos.getColumna() ;
                } else if (e instanceof Extraterrestre) {
                    line = "Extraterrestre"+ " "+ pos.getRenglon() + " "+ pos.getColumna() ;
                } else if (e instanceof Roca) {
                    line = "Roca" + " "+ pos.getRenglon() + " "+ pos.getColumna();
                } else if (e instanceof Bomba) {
                    Bomba b = (Bomba) e;
                    line = "Bomba"+ " "+ pos.getRenglon() + " "+ pos.getColumna() +" "+ b.getRadio();
                }

                if(!line.isEmpty()){
                    pw.println(line);
                }
            }
        } catch (IOException e) {
            System.out.println("Error al escribir el archivo: " + e.getMessage());
        }
    }

     @Override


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