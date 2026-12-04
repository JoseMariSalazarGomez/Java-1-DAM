
import clases.Coordenada;
import clases.Tablero;
import java.util.Scanner;



public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Tablero test = new Tablero(10);

        test.rellenarHuecos();
        test.mostrarTablero();

        String entrada;

        do {
            System.out.print("Introduce dos coordenadas (Q para salir): ");
            entrada = sc.nextLine();

            if (!entrada.equalsIgnoreCase("Q")) {
                String[] coordenadas = entrada.trim().split("\\s+");

                String coordenada1 = coordenadas[0];
                String coordenada2 = coordenadas[1];

                Coordenada cd1 = new Coordenada(coordenada1);
                Coordenada cd2 = new Coordenada(coordenada2);
                cd1.mostrarCoordenada();
                System.out.println();
                cd2.mostrarCoordenada();
                System.out.println();

            }

        } while (!entrada.equalsIgnoreCase("Q"));
    }
}
