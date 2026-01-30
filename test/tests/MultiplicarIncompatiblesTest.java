package tests;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import matrices.DimensionesIncompatibles;
import matrices.Matriz;

public class MultiplicarIncompatiblesTest {

    @Test
    void multiplicar_dimensionesIncompatibles_lanzaExcepcion() {
        // Arrange
        Matriz a = new Matriz(2, 3, false); // 2x3
        Matriz b = new Matriz(4, 2, false); // 4x2 -> incompatible

        // Act + Assert
        assertThrows(DimensionesIncompatibles.class, () -> Matriz.multiplicarDosMatrices(a, b));
    }
}
