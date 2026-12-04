package clases;

public class Tablero {
    private static final int VACIO = 0;

    char[] letras = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J'};
    private static final String SIMBOLO_FICHA = "\u25CF";
    private static final String SIMBOLO_VACIO = "\u25A1";
    private static final String RESET = "\u001B[H\u001B[2J";

    private static final int MAXIMO = 10;
    private static final int MINIMO = 5;
    private static final String[] COLORES = {
        "\u001B[90m", // Gris
        "\u001B[91m", // Rojo
        "\u001B[94m", // Azul
        "\u001B[92m", // Verde
        "\u001B[93m", // Amarillo
        "\u001B[95m"  // Morado
    };

    private int[][] tablero;

    public Tablero(int sizeTablero)  {

        if ((sizeTablero >= MINIMO) && (sizeTablero <= MAXIMO)) {
            tablero = new int[sizeTablero][sizeTablero];
        } else {
            throw new IllegalArgumentException("**Error: Valores incorrectos, dimension entre 5 y 10"); 
        }

    }


    public void rellenarHuecos() {
        for (int i = 0; i < this.tablero.length; i++) {
            for (int j = 0; j < this.tablero[i].length; j++) {
                if (this.tablero[i][j] == VACIO) {
                    this.tablero[i][j] = (int) ((Math.random()*5)+1);
                }
            }
        }
    }


    private void pintarCuadrado(String esquinaIzq, String esquinaDer) {
        System.out.printf("   %s", esquinaIzq);
        for (int i = 0; i < this.tablero.length; i++) {System.out.print("\u2500\u2500\u2500\u2500");}
        System.out.printf("%s\n", esquinaDer);
    }

    public void mostrarTablero() {

        // Columnas
        System.out.print("     ");
        for (int i = 0; i < this.tablero.length; i++) {
            System.out.printf("%s   ", letras[i]);
        }
        System.out.println();

        // Línea superior
        pintarCuadrado("\u250C", "\u2510");

        // Filas y relleno
        for (int i = 0; i < this.tablero.length; i++) {
            System.out.printf("%-2d \u2502", (i + 1));
            for (int j = 0; j < this.tablero[i].length; j++) {
                int valor = tablero[i][j];
                System.out.printf("%s %s  \u001B[0m", COLORES[valor], SIMBOLO_FICHA);
            }
            System.out.println("\u2502");
        }

        // Línea inferior
        pintarCuadrado("\u2514", "\u2518");
    }


}