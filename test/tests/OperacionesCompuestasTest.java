package tests;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import matrices.Matriz;

public class OperacionesCompuestasTest {

    @Test
    void dobleTraspuesta_devuelveOriginal() {
        // Arrange
        Matriz z = new Matriz(new int[][]{
            {2,0,1},
            {3,5,6},
            {7,8,9}
        });

        // Act
        Matriz r = Matriz.traspuesta(Matriz.traspuesta(z));

        // Assert
        for (int f = 0; f < 3; f++) {
            for (int c = 0; c < 3; c++) {
                assertEquals(z.get(f,c), r.get(f,c));
            }
        }
    }

    @Test
    void traspuestaDeProducto_igualA_productoDeTraspuestas() throws Exception {
        // Arrange
        Matriz z = new Matriz(new int[][]{
            {1,2,0},
            {0,1,0},
            {3,0,1}
        });

        Matriz q = new Matriz(new int[][]{
            {1,0,2},
            {2,1,0},
            {0,3,1}
        });

        // Act
        Matriz left = Matriz.traspuesta(Matriz.multiplicarDosMatrices(z, q)); // (Z·Q)^T
        Matriz right = Matriz.multiplicarDosMatrices(Matriz.traspuesta(q), Matriz.traspuesta(z)); // Q^T·Z^T

        // Assert
        for (int f = 0; f < 3; f++) {
            for (int c = 0; c < 3; c++) {
                assertEquals(left.get(f,c), right.get(f,c));
            }
        }
    }
}
