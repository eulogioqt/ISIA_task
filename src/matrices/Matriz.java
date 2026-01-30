/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package matrices;

import java.awt.Dimension;
import java.util.Random;

/**
 *
 * @author galvez
 */
public class Matriz {
    private int[][]datos;
    private Random rnd = new Random();
    
    public Matriz(int filas, int columnas, boolean inicializarAleatorio){
        datos = new int[columnas][];
        for(int i=0; i<columnas; i++){
            datos[i] = new int[filas];
            if (inicializarAleatorio)
                for(int j=0; j<filas; j++)
                    datos[i][j] = rnd.nextInt(100);
        }
    }
    
    public Matriz(int[][] valores) {
        int filas = valores.length;
        int columnas = valores[0].length;

        datos = new int[columnas][];
        for (int c = 0; c < columnas; c++) {
            datos[c] = new int[filas];
            for (int f = 0; f < filas; f++) {
                datos[c][f] = valores[f][c];
            }
        }
    }

    public int get(int fila, int columna) {
        return datos[columna][fila];
    }
    
    public Matriz(Dimension d, boolean inicializarAleatorio){
        this(d.height, d.width, inicializarAleatorio);
    }
    
    public Dimension getDimension(){
        return new Dimension(datos.length, datos[0].length);
    }
    
    public static Matriz multiplicarDosMatrices(Matriz a, Matriz b) throws DimensionesIncompatibles {
        int filasA = a.getDimension().height;
        int columnasA = a.getDimension().width;

        int filasB = b.getDimension().height;
        int columnasB = b.getDimension().width;

        // Se puede multiplicar solo si columnasA == filasB
        if (columnasA != filasB) {
            throw new DimensionesIncompatibles("Las dimensiones de las matrices no hacen compatible la multiplicación.");
        }

        Matriz r = new Matriz(filasA, columnasB, false);

        for (int fila = 0; fila < filasA; fila++) {
            for (int col = 0; col < columnasB; col++) {
                int suma = 0;
                for (int k = 0; k < columnasA; k++) {
                    suma += a.datos[k][fila] * b.datos[col][k];
                }
                r.datos[col][fila] = suma;
            }
        }
        return r;
    }
    
    public static Matriz sumarDosMatrices(Matriz a, Matriz b) throws DimensionesIncompatibles { 
        if(! a.getDimension().equals(b.getDimension())) throw new DimensionesIncompatibles("La suma de matrices requiere matrices de las mismas dimensiones");        
        int i, j, filasA, columnasA; 
        filasA = a.getDimension().height; 
        columnasA = a.getDimension().width; 
        Matriz matrizResultante = new Matriz(filasA, columnasA, false);
        for (j = 0; j < filasA; j++) { 
            for (i = 0; i < columnasA; i++) { 
                matrizResultante.datos[i][j] += a.datos[i][j] + b.datos[i][j]; 
            } 
        } 
        return matrizResultante; 
    } 

    public static Matriz traspuesta(Matriz a) {
        int filasA = a.getDimension().height;
        int columnasA = a.getDimension().width;

        Matriz t = new Matriz(columnasA, filasA, false);

        for (int fila = 0; fila < filasA; fila++) {
            for (int col = 0; col < columnasA; col++) {
                t.datos[fila][col] = a.datos[col][fila];
            }
        }
        return t;
    }
    
    @Override
    public String toString(){
        String ret = "";
        ret += "[\n";
        for (int i = 0; i < getDimension().width; i++) {
            ret += "(";
            for (int j = 0; j < getDimension().height; j++) {  
                ret += String.format("%3d", datos[i][j]); 
                if (j != getDimension().height - 1) ret += ", ";
            } 
            ret += ")";
            if (i != getDimension().width - 1) ret += ",";
            ret += "\n";
        } 
        ret += "]\n";
        return ret;
    }
}
