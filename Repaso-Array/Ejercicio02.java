import java.util.Scanner;

public class Ejercicio02 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int[] numeros = new int[100];
        boolean[] cambiado = new boolean[100];

        
        for (int i = 0; i < 100; i++) {
            numeros[i] = (int) (Math.random() * 21);
            System.out.print(numeros[i] + " ");
        }
        System.out.println();

        
        System.out.print("Valor a cambiar: ");
        int viejo = entrada.nextInt();
        System.out.print("Valor nuevo: ");
        int nuevo = entrada.nextInt();

        
        for (int i = 0; i < 100; i++) {
            if (numeros[i] == viejo) {
                numeros[i] = nuevo;
                cambiado[i] = true;
            }
        }

        
        for (int i = 0; i < 100; i++) {
            if (cambiado[i]) {
                System.out.print("\"" + numeros[i] + "\" ");
            } else {
                System.out.print(numeros[i] + " ");
            }
        }
        System.out.println();
    }
}