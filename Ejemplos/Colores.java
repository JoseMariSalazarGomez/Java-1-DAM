public class Colores {

        public static void main(String[] args) {
            {}

        // Colores de la tinta
        System.out.println("\033[30mColor\033[0m") ;
        System.out.println("\033[31mColor\033[0m") ;
        System.out.println("\033[32mColor\033[0m") ;
        System.out.println("\033[33mColor\033[0m") ;
        System.out.println("\033[34mColor\033[0m") ;
        System.out.println("\033[35mColor\033[0m") ;
        System.out.println("\033[36mColor\033[0m") ;
        System.out.println("\033[37mColor\033[0m") ;

        // Colores del fondo

        System.out.println("\033[40mNegro\033[0m") ;
        System.out.println("\033[41mRojo\033[0m") ;
        System.out.println("\033[42mVerde\033[0m") ;
        System.out.println("\033[43mAmarillo\033[0m") ;
        System.out.println("\033[44mAzul\033[0m") ;
        System.out.println("\033[45mMagenta\033[0m") ;
        System.out.println("\033[46mColor\033[0m") ;
        System.out.println("\033[47mColor\033[0m") ;

        System.out.println("") ;

        // Colores de RGB personalizados

        System.out.println("\033[48;2;237;255;219mColor Amarillo\033[0m") ;

        System.out.println("\033[38;5;123;86;219mColor Malva\033[0m") ;

        System.out.println("") ;

        System.out.println("\033[1m- Negrita\033[0m") ;
        System.out.println("\033[3m- Italica\033[0m") ;
        System.out.println("\033[4m- Subrayado\033[0m") ;

        // Caracteres UNICODE
        System.out.println("Cara feliz: \u263A") ;
        System.out.println("Rana: \uD83D\uDC38") ;
        System.out.println("Robot: \uD83E\uDD16") ;
        System.out.println("Fantasma: \uD83D\uDC7B") ;

        // Impresion con formato
        int a = 21 ;
        int b = 13 ;
        int resultado ;

        resultado = a * b ;
        
        System.out.printf("El resultado de multiplicar %d y %d es igual a %d",a,b,resultado) ;
    }
}