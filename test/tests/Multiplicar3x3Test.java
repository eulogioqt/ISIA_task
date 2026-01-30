package tests;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import matrices.Matriz;

public class Multiplicar3x3Test {

    @Test
    void multiplicar_3x3_resultadoEsperado() throws Exception {
        // Arrange
        Matriz a = new Matriz(new int[][]{
            {1,2,3},
            {4,5,6},
            {7,8,9}
        });

        Matriz b = new Matriz(new int[][]{
            {1,0,0},
            {0,1,0},
            {0,0,1}
        });

        // Act
        Matriz r = Matriz.multiplicarDosMatrices(a, b);

        // Assert
        for (int f = 0; f < 3; f++) {
            for (int c = 0; c < 3; c++) {
                assertEquals(a.get(f,c), r.get(f,c));
            }
        }
    }
}
