package dam.ed;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class PilaTest {
    @Test
    void testApilarIncrementaTamano() throws Exception {
        Pila pila = new Pila(10);
        pila.apilar("Elemento 1");
        pila.apilar("Elemento 2");
        assertEquals(2, pila.getTamaño());

        pila.apilar("Elemento 3");
        assertEquals(3, pila.getTamaño());
    }
    @Test
    void testDesbordamientoPila() throws Exception {
        Pila pilaCorta = new Pila(2);
        pilaCorta.apilar("A");
        pilaCorta.apilar("B");
        assertThrows(Exception.class, () -> pilaCorta.apilar("C"));

        Pila pilaLarga = new Pila(5);
        for (int i = 0; i < 5; i++) {
            pilaLarga.apilar("Elemento " + i);
        }
        assertThrows(Exception.class, () -> pilaLarga.apilar("Elemento 6"));
    }


}