
import java.util.Scanner;

public class Ejercicio08 {
    private static final int FILAS = 8;
    private static final int COLUMNAS = 8;

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int[][] tablaAjedrez = new int[FILAS][COLUMNAS];

        System.out.print("Introduce la fila del alfil (0-7): ");
        int fila = entrada.nextInt();

        System.out.print("Introduce la columna del alfil (0-7): ");
        int columna = entrada.nextInt();


        if (((fila >= 0) && (fila < FILAS)) && ((columna >= 0) && (columna < COLUMNAS))) {
            insertarAlfil(fila, columna, tablaAjedrez);
            mostrar(tablaAjedrez, fila, columna);
        } else {
            System.out.println("Posición no válida");
        }
    }

    private static void insertarAlfil(int fila, int columna, int[][] tabla) {
        tabla[fila][columna] = 1;
    }

    private static void mostrar(int[][] tabla, int fila, int columna) {
        for (int fil = 0; fil < FILAS; fil++) {
            System.out.printf("%s -",fil+1);
            for (int col = 0; col < COLUMNAS; col++) {
                if (tabla[fil][col] == 1) {
                    System.out.print("|A|");      
                } else if ((Math.abs(fil - fila) == Math.abs(col - columna))) {
                    System.out.print("|X|");
                } else {
                    System.out.print("| |");
                }
            }
            System.out.println();
        }
        System.out.print("   ------------------------\n");
        System.out.print("    a  b  c  d  e  f  g  h");
    }

    
}
