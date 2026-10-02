public class Ejercicio08 {

    // Definimos constante del IVA
    public static  float IVA = 0.21f ;
    public static void main(String[] args) {

        float precioCuaderno = 5.50f;
        float precioBoli = 2.40f;
        float precioCarpeta = 3.25f;

        int cantidaCuadernos = 2 ;
        int cantidaBolis = 3 ;
        int cantidaCarpetas = 1 ;

        float precio = (precioCuaderno*cantidaCuadernos) + (precioBoli*cantidaBolis) + (precioCarpeta*cantidaCarpetas) ;
        float ivaImporte = precio*IVA ;
        float precioTotal = precio + ivaImporte;


        // Título
        System.out.printf("\033[1m%26s\033[0m\n", "PAPELERÍA JAVA");

        // Cabezera
        System.out.println("--------------------------------------------");
        System.out.printf("\033[1m%-20s%-10s%10s\033[0m\n", "Articulo", "Unidades", "Importe");
        System.out.println("--------------------------------------------");

        // Cuerpo de la tabla
        System.out.printf("1m%-20s%8d%10.2f €\n", "Cuaderno", cantidaCuadernos, precioCuaderno);
        System.out.printf("1m%-20s%8d%10.2f €\n", "Cuaderno", cantidaCarpetas, precioCarpeta);
        System.out.printf("1m%-20s%8d%10.2f €\n", "Cuaderno", cantidaBolis, precioBoli);
        System.out.println("--------------------------------------------");
        
        // Pie de tabla
        System.out.printf("\033[1mTotal\033[0m%35.2f €", precioTotal); 
        System.out.printf("IVA Incluído: %.0f%%\n", IVA*100);
        
        // Despedida
        System.out.printf("\033[1m%26s\033[0m\n", "¡Gracias por su compra!");

    }

}