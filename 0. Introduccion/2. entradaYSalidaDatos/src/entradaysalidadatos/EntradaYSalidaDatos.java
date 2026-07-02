package entradaysalidadatos;
import java.util.Scanner;

/**
 *
 * @author Javier
 */
public class EntradaYSalidaDatos {
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int numero;
        
        System.out.println("Digite un numero: ");
        numero = entrada.nextInt();
        System.out.println("El numero es: "+numero);
    }
    
}
