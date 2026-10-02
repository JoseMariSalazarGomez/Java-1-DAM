import java.util.Scanner;


public class IfPrueba {

    public static void main(String[] args) {

        int nota;
        Scanner entrada = new Scanner(System.in);

        System.out.println("Introduce tu nota: ");
        nota = entrada.nextInt();
        /* 
        if (nota < 5) {
            System.out.println("Estás suspenso");
        } else if (nota < 7) {
            System.out.println("Estás aprobado");
        } else if (nota < 9) {
            System.out.println("Estás notable");
        } else {
            System.out.println("Estás sobresaliente");
        }*/

        if (nota >= 0 && nota <= 4) {
            System.out.println("Estás suspenso");
        }

        if (nota >= 5 && nota <= 6) {
            System.out.println("Estás aprobado");
        }

        if (nota >= 7 && nota <= 8) {
            System.out.println("Estás notable");
        }

        if (nota >= 9 && nota <= 10) {
            System.out.println("Estás sobresaliente");
        }

        entrada.close();

    }
 
}