
import java.util.InputMismatchException;
import java.util.Scanner;



public class Main {
    //Declaracion de variables globales
    private static final int ALMACENES = 4;
    private static final int PRODUCTOS = 5;

public static void main(String[] args) {
    Scanner entrada = new Scanner(System.in);
    int[][] almacen = new int[ALMACENES][PRODUCTOS];
    int opcion = -1;
    inicilizar(almacen);

    do {
        System.out.print("\033[H\033[2J");
        System.out.flush();

        System.out.println("=== GESTIÓN DE INVENTARIO ===");
        System.out.println("1. Mostrar inventario completo");
        System.out.println("2. Consultar stock de un almacén");
        System.out.println("3. Consultar stock de un producto");
        System.out.println("4. Alertas de stock bajo (< 5 uds)");
        System.out.println("5. Estadisticas generales");
        System.out.println("0. Salir");
        System.out.println();
        System.out.print("Elige opción: ");

        try {
            opcion = entrada.nextInt();
            entrada.nextLine();

            switch (opcion) {
                case 1:
                    mostrarInventario(almacen); break;
                case 2:
                    mostrarStockAlmacen(almacen); break;
                case 3:
                    mostrarStockProducto(almacen); break;
                case 4:
                    alertaStockBajo(almacen); break;
                case 5:
                    estadisticas(almacen); break;
                case 0:
                    System.out.print("Saliendo del sistema de gestión..."); break;
                default:
                    System.out.print("Opción no válida o no implementada.");
            }
        } catch (InputMismatchException ime) {
            System.out.print("Error: debes introducir un número.");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.print("Error: almacén o producto fuera de rango.");
        }

        if (opcion != 0) {
            System.out.print("\n\nPulsa ENTER para continuar...");
            entrada.nextLine();
        }
    } while (opcion != 0);
}



    /**
     * Creamos el metodo inicializar que iniciliza el array bidimensional con valores aleatorios
     * @param tabla
     */
    private static void inicilizar(int[][] tabla) {
        for (int i = 0; i < ALMACENES; i++) {
            for (int j = 0; j < PRODUCTOS; j++) {
                int valorAleatorio = (int) (Math.random()*50);
                tabla[i][j] = valorAleatorio;   
            }
        }
    } 


    /**
     * Creamos el metodo mostrarInventario para mostrar visualmente el inventario del almacen
     * @param tabla
     */
    private static void mostrarInventario(int[][] tabla) {
        System.out.print("       ");
        for (int i = 0; i < PRODUCTOS; i++) {
            System.out.printf("  P%d", i);
        }
        System.out.print("\n       +--------------------\n");
        for (int i = 0; i < ALMACENES; i++) {
            System.out.printf("Alm %d |", i);
            for (int j = 0; j < PRODUCTOS; j++) {
                System.out.printf("%4d", tabla[i][j]);  
            }
            System.out.println();
        }
    }



    /**
     * Creamos un metodo para mostrar el Stock de cada almacen con una pregunta al usuario
     * @param tabla
     */
    private static void mostrarStockAlmacen(int[][] tabla) {
        //Variables y preguntas
        Scanner entrada = new Scanner(System.in);
        System.out.print("Introduce número de almacén (0-3): ");
        int numAlmacen = entrada.nextInt();
        System.out.println();

        //Bucle para mostrar los productos del almacen seleccionado
        System.out.printf("-> Almacén %d: ", numAlmacen);
        for (int i = 0; i < PRODUCTOS; i++) {
            System.out.printf(" P%d (%d) |", i, tabla[numAlmacen][i]);
        }

        //Calculamos el total que tiene de productos el almacen seleccionado
        System.out.println();
        System.out.print("-> Total almacenado: ");
        int valor = 0;
        for (int i = 0; i < PRODUCTOS; i++) {
            valor += tabla[numAlmacen][i];
        }
        System.out.printf("%d unidades.",valor);
    }



    /**
     * Mostrar el stock de productos de cada columna
     * @param tabla
     */
    private static void mostrarStockProducto(int[][] tabla) {
        //Variables y preguntas
        Scanner entrada = new Scanner(System.in);
        System.out.print("Introduce número de producto (0-4): ");
        int numProducto = entrada.nextInt();
        System.out.println();
        //Bucle para mostrar los productos seleccionados
        System.out.printf("-> Producto %d: ", numProducto);
        for (int i = 0; i < ALMACENES; i++) {
            System.out.printf(" P%d (%d) |", i, tabla[i][numProducto]);
        }

        //Calculamos el total que tiene de productos
        System.out.println();
        System.out.print("-> Total almacenado: ");
        int valor = 0;
        for (int i = 0; i < ALMACENES; i++) {
            valor += tabla[i][numProducto];
        }

        //Mostrar por pantalla lo calculado anteriormente
        System.out.printf("%d unidades.",valor);
    }



    /**
     * Metodo para alertar al usuario con todos los productos que son menores de 5 (Si tiene 0 ponemos un AGOTADO al final)
     * @param tabla
     */
    private static void alertaStockBajo(int[][] tabla) {
        for (int i = 0; i < ALMACENES; i++) {
            for (int j = 0; j < PRODUCTOS; j++) {
                if (tabla[i][j] == 0) {
                    System.out.printf("[ALERTA] Alm %d - Producto %d: %d uds. (AGOTADO)\n", i, j,tabla[i][j]); 
                } else if (tabla[i][j] < 5) {
                    System.out.printf("[ALERTA] Alm %d - Producto %d: %d uds.\n", i, j,tabla[i][j]);   
                } 
            }
        }
    }



    /**
     * Mostramos las estadisticas del almacen
     * @param tabla
     */
    private static void estadisticas(int[][] tabla) {
        //Variables y preguntas
        System.out.println("=== ESTADISTICAS DE RED ===");
        System.out.print("Almacen más saturado");
        int valor = 0;
        int auxiliar = 0;
        int almacen = 0;

        //Calculamos el almacen que ocupa más
        for (int i = 0; i < ALMACENES; i++) {
            for (int j = 0; j < PRODUCTOS; j++) {
                valor += tabla[i][j];
            }
            if (auxiliar < valor) {
                auxiliar = valor;
                almacen = i;
            }
            valor = 0;
        }

        //Mostrar por pantalla lo calculado anteriormente
        System.out.printf("Almacen más saturado: Almacén %d (%d uds)", almacen, auxiliar);
    }



}