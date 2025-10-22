package pruebas10; 

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;


public class BombaTest {


    @Test
    void testDestruir() {
        Bomba bomba = new Bomba(null, null, 0);
        String mensaje = bomba.destruir();
        assertEquals("Bomba  destruida.", mensaje, "El mensaje de destrucción no es el esperado");
    }

    @Test
    void testBombaDetonarLogicaDeMain() {
        // --- ARRANGE (Preparar) ---
        Escenario e = new Escenario("Nostromo");
        
        // (Nota: No necesitamos guardar las variables, solo agregarlas)
        e.agregarElemento(new Terricola("Ripley", e, new Posicion(3, 2))); // T
        e.agregarElemento(new Extraterrestre("Alien", e, new Posicion(3, 5))); // E
        e.agregarElemento(new Roca(e, new Posicion(4, 3))); // R
        Bomba b = new Bomba(e, new Posicion(4, 4), 1); // B
        e.agregarElemento(b);

        // --- ASSERT (Verificar estado inicial) ---
        String estadoInicial = e.toString();
        // System.out.println(estadoInicial); // Descomenta esto para ver el grid
        
        assertTrue(estadoInicial.contains("T"), "El Terricola debe estar en el grid inicial");
        assertTrue(estadoInicial.contains("E"), "El Alien debe estar en el grid inicial");
        assertTrue(estadoInicial.contains("R"), "La Roca debe estar en el grid inicial");
        assertTrue(estadoInicial.contains("B"), "La Bomba debe estar en el grid inicial");

        // --- ACT (Actuar) ---
        b.detonar();

        // --- ASSERT (Verificar estado final) ---
        String estadoFinal = e.toString();
        // System.out.println(estadoFinal); // Descomenta esto para ver el grid
        
        // Verificamos lo que DEBE seguir ahí
        assertTrue(estadoFinal.contains("R"), "La Roca debe sobrevivir");
        assertTrue(estadoFinal.contains("T"), "Ripley debe sobrevivir");

        // Verificamos lo que DEBE desaparecer
        assertFalse(estadoFinal.contains("E"), "El Alien (E) debió ser destruido");
        
        // (LA CORRECCIÓN IMPORTANTE)
        // La bomba en (4,4) se destruye a sí misma Y al Alien en (3,5)
        // porque el radio 1 cubre (3,4), (3,5), (4,3), (4,4), (4,5)
        assertFalse(estadoFinal.contains("B"), "La Bomba (B) debió destruirse a sí misma");
    }

    @Test
    void testGetRadio() {
        Posicion pos = new Posicion(5, 5);
        Bomba bomba = new Bomba(null, pos, 3); // Radio 3
        int radio = bomba.getRadio();
        assertEquals(3, radio, "getRadio() debe devolver el valor configurado");
    }

    @Test
    void testToString() {
        Posicion pos = new Posicion(4, 4);
        Bomba bomba = new Bomba(null, pos, 2); // Radio 2
        String resultado = bomba.toString();
        String esperado = "Bomba en (4,4) con radio 2";
        assertEquals(esperado, resultado, "El formato de toString() no es el esperado");
    }
}