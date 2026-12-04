
import java.util.Scanner;



public class Ejercicio09 {
    private static final int N = 4;
    public static void main(String[] args) {
        int[][] panel = new int[N][N];

        inicializar(panel);
        mostrar(panel);
        pulsarCelda(panel);
        mostrar(panel);
        pulsarCelda(panel);
        mostrar(panel);
        pulsarCelda(panel);
        mostrar(panel);
        pulsarCelda(panel);
        mostrar(panel);
        
    }

    public static void inicializar(int[][] tabla) {

        int cambios = (int) (Math.random()*10);

        while (cambios > 0) {
            int columna = (int) (Math.random()*4);
            int fila = (int) (Math.random()*4);
            for (int i = 0; i < fila; i++) {
                if (tabla[i][columna] == 2) {
                    tabla[i][columna] = 0;
                } else {
                    tabla[i][columna] += 1;
                }
            }  

            for (int i = 0; i < columna+1; i++) {
                if (tabla[fila][i] == 2) {
                    tabla[fila][i] = 0;
                } else {
                    tabla[fila][i] += 1;
                }
            } 
            cambios -=1;
        }
    }

    
    public static void mostrar(int[][] tabla) {
        System.out.print("   ");
        for (int i = 0; i < N; i++) {
            System.out.printf(" %d", i);
        }
        System.out.print("\n  +");
        for (int i = 0; i < N; i++) {System.out.print("--");}
        System.out.println();

        for (int i = 0; i < N; i++) {
            System.out.printf("%s |",i);
            for (int j = 0; j < N; j++) {
                System.out.printf(" %d", tabla[i][j]);
            }
            System.out.println();
        }
    }

    public static void pulsarCelda(int[][] tabla) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Introduce fila: ");
        int fila = entrada.nextInt();

        
        System.out.print("Introduce fila: ");
        int columna = entrada.nextInt();


        for (int i = 0; i < fila; i++) {
            if (tabla[i][columna] == 2) {
                tabla[i][columna] = 0;
            } else {
                tabla[i][columna] += 1;
            }
        }  

        for (int i = 0; i < columna+1; i++) {
            if (tabla[fila][i] == 2) {
                tabla[fila][i] = 0;
            } else {
                tabla[fila][i] += 1;
            }
        } 
    }

    public static void comprobarWin(int[][] tabla) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Introduce fila: ");
        int fila = entrada.nextInt();

        
        System.out.print("Introduce fila: ");
        int columna = entrada.nextInt();


        for (int i = 0; i < fila; i++) {
            if (tabla[i][columna] == 2) {
                tabla[i][columna] = 0;
            } else {
                tabla[i][columna] += 1;
            }
        }  

        for (int i = 0; i < columna+1; i++) {
            if (tabla[fila][i] == 2) {
                tabla[fila][i] = 0;
            } else {
                tabla[fila][i] += 1;
            }
        } 
    }
}
