import java.util.Scanner;

public class Ejercicio05 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Introduzca el numero total de nombres de reyes: ");
        int total = entrada.nextInt();
        entrada.nextLine(); 

        String[] reyes = new String[total];
        System.out.println("Vaya introduciendo los nombres de los reyes y pulsando INTRO.");
        for (int i = 0; i < total; i++) {
            reyes[i] = entrada.nextLine();
        }

        System.out.println();
        System.out.println("Los reyes introducidos son:");
        for (int i = 0; i < total; i++) {
            
            int ordinal = 0;
            for (int j = 0; j <= i; j++) {
                if (reyes[j].equals(reyes[i])) {
                    ordinal++;
                }
            }
            System.out.println(reyes[i] + " " + ordinal + "º");
        }
    }
}