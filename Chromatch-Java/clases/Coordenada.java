package clases;

public class Coordenada {

    private int fila;
    private int columna;
    char[] letras = {
    'A', 'B', 'C', 'D', 'E', 'F', 'G',
    'H', 'I', 'J', 'K', 'L', 'M', 'N',
    'O', 'P', 'Q', 'R', 'S', 'T', 'U',
    'V', 'W', 'X', 'Y', 'Z'
    };

    private boolean letraValidada;

    /**
     * Si no sigue x condiciones IllegalArgunemnt
     * Longitud 2 o mas
     * la columna esta respresentada por una letra entre A-Z
     * Recordad que las filas empiezan en 1 en el tablero y 0 en la matriz
     * se admiten mayus y minusculas
     */

    public Coordenada(String coordenada) {
        char coordenadaLetra = Character.toUpperCase(coordenada.charAt(0));
        for (int i = 0; i < letras.length; i++) {
            if (coordenadaLetra == letras[i]) {
                this.letraValidada = true;
            }
        }   

        if ((coordenada.length() >= 2) && (coordenada.charAt(1) <= '9') && letraValidada) {
            this.fila = Integer.parseInt(coordenada.substring(1)) - 1;
            if (this.fila < 0) {
                this.fila = 0;
            }

            for (int i = 0; i < 10; i++) {
                if (letras[i] == coordenadaLetra) {
                    this.columna = i;
                }
            }
            
        } else {
            throw new IllegalArgumentException("**Error: Valores incorrectos. Segundo caracter es un número y debe tener mas de 2 caracteres"); 
        }
    }

    public int getFila() {
        return fila;
    }

    public int getColumna() {
        return columna;
    }

    public void mostrarCoordenada() {
        System.out.printf("\033[32mFila: %d, columna: %d\033[0m",this.fila, this.columna);
    }


    
}
