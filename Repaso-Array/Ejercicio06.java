import java.util.Scanner;

public class Ejercicio06 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int[] array = new int[10];

        
        for (int i = 0; i < 10; i++) {
            array[i] = (int) (Math.random() * 501);
            System.out.print(array[i] + " ");
        }
        System.out.println();

        
        int numero = 0;
        boolean encontrado = false;
        while (!encontrado) {
            System.out.print("Introduce un número del array: ");
            numero = entrada.nextInt();

            for (int i = 0; i < 10; i++) {
                if (array[i] == numero) {
                    encontrado = true;
                }
            }

            if (!encontrado) {
                System.out.println("El número no está en el array.");
            }
        }

        
        while (array[0] != numero) {
            int ultimo = array[9];
            for (int i = 9; i > 0; i--) {
                array[i] = array[i - 1];
            }
            array[0] = ultimo;
        }

        
        for (int i = 0; i < 10; i++) {
            System.out.print(array[i] + " ");
        }
        System.out.println();
    }
}