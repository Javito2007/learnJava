package pkg1.clasemath;
import java.util.Scanner;

/**
 *
 * @author Javier
 */
public class ClaseMath {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entrada=new Scanner(System.in);
        
        double raiz=Math.sqrt(36.67);
        double base=5, exponente=2;
        double resultado=Math.pow(base, exponente);
        double numero=4.56; 
        float resultado1=Math.round(numero);
        double num=Math.random();
        
        System.out.println(num);
        System.out.println(resultado1);
        System.out.println(resultado);
        System.out.println(raiz);
    }
}
