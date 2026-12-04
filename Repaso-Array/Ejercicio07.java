import java.util.Scanner;

public class Ejercicio07 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int[] numeros = new int[10];

        System.out.println("Vaya introduciendo números enteros y pulsando INTRO:");
        for (int i = 0; i < 10; i++) {
            numeros[i] = entrada.nextInt();
        }

        
        int posMax = 0;
        int posMin = 0;
        for (int i = 1; i < 10; i++) {
            if (numeros[i] > numeros[posMax]) {
                posMax = i;
            }
            if (numeros[i] < numeros[posMin]) {
                posMin = i;
            }
        }

        System.out.println();
        for (int i = 0; i < 10; i++) {
            if (i == posMax) {
                System.out.println(numeros[i] + " máximo");
            } else if (i == posMin) {
                System.out.println(numeros[i] + " mínimo");
            } else {
                System.out.println(numeros[i]);
            }
        }
    }
}