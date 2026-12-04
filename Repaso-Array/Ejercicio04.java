public class Ejercicio04 {
    public static void main(String[] args) {
        int[] original = new int[20];
        int[] resultado = new int[20];

        
        for (int i = 0; i < 20; i++) {
            original[i] = (int) (Math.random() * 101);
        }

        System.out.println("Array original:");
        for (int i = 0; i < 20; i++) {
            System.out.print(original[i] + " ");
        }
        System.out.println();

        
        int posicion = 0;
        for (int i = 0; i < 20; i++) {
            if (original[i] % 2 == 0) {
                resultado[posicion] = original[i];
                posicion++;
            }
        }

        
        for (int i = 0; i < 20; i++) {
            if (original[i] % 2 != 0) {
                resultado[posicion] = original[i];
                posicion++;
            }
        }

        System.out.println("Array con los pares al principio:");
        for (int i = 0; i < 20; i++) {
            System.out.print(resultado[i] + " ");
        }
        System.out.println();
    }
}