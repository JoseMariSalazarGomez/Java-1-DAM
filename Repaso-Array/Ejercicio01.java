import java.util.Scanner;

public class Ejercicio01 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int[] numeros = new int[8];

        System.out.println("Introduzca 8 numeros enteros, pulse INTRO despues de cada número:");
        for (int i = 0; i < 8; i++) {
            numeros[i] = entrada.nextInt();
        }

        System.out.println();
        for (int i = 0; i < 8; i++) {
            if (numeros[i] % 2 == 0) {
                System.out.println(numeros[i] + " par");
            } else {
                System.out.println(numeros[i] + " impar");
            }
        }
    }
}