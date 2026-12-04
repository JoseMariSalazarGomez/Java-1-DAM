import java.util.Scanner;

public class Ejercicio10 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Introduce numero: ");
        int valor = entrada.nextInt();

        boolean primo = valor >= 2;

        for (int i = 2; i*i <= valor && primo; i++) {
            if (valor % i == 0) {
                primo = false;
            }
            
        }

        System.out.println(primo? "Es primo" : "No es primo");

        entrada.close();
    }
}