import java.util.Scanner;


public class TernarioPrueba {

    public static void main(String[] args) {

        int valor;
        Scanner entrada = new Scanner(System.in);

        System.out.println("Introduce valor: ");
        valor = entrada.nextInt();


        System.out.print(valor >= 5 ? "APROBADO": "SUSPENSO");

//      if (valor >= 5) {
//          System.out.print("APROBADO");     
//      } else {
//          System.out.print("SUSPENSO"); 
//      } 


        entrada.close();

    }
 
}