import java.util.Scanner;


public class SeleccionIf {

    public static void main(String[] args) {

        int edad;
        Scanner entrada = new Scanner(System.in);

        System.out.println("Introduce tu edad: ");
        edad = entrada.nextInt();

        if (edad >=18) {
            System.out.println("Eres mayor de edad.");
        } else {
            System.out.println("Eres mayor de edad.");
        }

        entrada.close();

    }
 
}