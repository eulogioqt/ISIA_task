package tests;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import matrices.Matriz;

public class Trasponer3x3Test {

    @Test
    void trasponer_3x3_resultadoEsperado() {
        // Arrange
        Matriz z = new Matriz(new int[][]{
            {1,2,3},
            {4,5,6},
            {7,8,9}
        });

        // Act
        Matriz t = Matriz.traspuesta(z);

        // Assert
        int[][] esperado = new int[][]{
            {1,4,7},
            {2,5,8},
            {3,6,9}
        };

        for (int f = 0; f < 3; f++) {
            for (int c = 0; c < 3; c++) {
                assertEquals(esperado[f][c], t.get(f,c));
            }
        }
    }
}
