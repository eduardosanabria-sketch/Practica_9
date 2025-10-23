package pruebas9;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class EscenarioTest {

    @Test
    void testAgregarElemento() {
        Escenario escenario = new Escenario("Escenario de Prueba");
        Roca r = new Roca(escenario, new Posicion(5, 5));
        escenario.agregarElemento(r);
        assertTrue(escenario.toString().contains("R"));
    }
    @Test
    void testDestruirElementosEnRango() {
        Escenario escenario = new Escenario("Escenario de Prueba");

        Roca roca = new Roca(escenario, new Posicion(2, 2)); 
        Extraterrestre alien = new Extraterrestre("Alien", escenario, new Posicion(2, 3));
        Terricola humano = new Terricola("Ripley", escenario, new Posicion(9, 9));
        Bomba bombaCentro = new Bomba(escenario, new Posicion(2, 1), 1);

        escenario.agregarElemento(roca);
        escenario.agregarElemento(alien);
        escenario.agregarElemento(humano);
        escenario.agregarElemento(bombaCentro);

        Posicion centroExplosion = new Posicion(2, 2);
        int radio = 1; 

        escenario.destruirElementos(centroExplosion, radio);

        // --- CAMBIO AQUÍ ---
        assertNotNull(escenario.campoDeBatalla[2][2]); 
        
        assertNull(escenario.campoDeBatalla[2][3]);
        assertNotNull(escenario.campoDeBatalla[9][9]);
        assertNotNull(escenario.campoDeBatalla[2][1]);
    }

    @Test
    void testDestruirElementosEnBorde() {
        Escenario escenario = new Escenario("Escenario de Prueba");

        Roca rocaEsquina = new Roca(escenario, new Posicion(0, 0));
        escenario.agregarElemento(rocaEsquina);

        Posicion centroEsquina = new Posicion(0, 0);
        int radio = 1; 

        assertDoesNotThrow(() -> {
            escenario.destruirElementos(centroEsquina, radio);
        });

        // --- CAMBIO AQUÍ ---
        assertNotNull(escenario.campoDeBatalla[0][0]);
    }
}
