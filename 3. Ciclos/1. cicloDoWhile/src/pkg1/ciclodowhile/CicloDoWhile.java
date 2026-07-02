package pkg1.ciclodowhile;

import java.util.Scanner;

public class CicloDoWhile {
    public static void main(String[] args) {
        /*Ciclo do While
        
        do{
            Instrucciones;
        }while(condicion);
        int i=11;
        do{
            System.out.println(i);
            i++;
        }while(i<=10);
        int i=10;
        do{
            System.out.println(i);
            i--;
        }while(i>=1);*/
        Scanner entrada = new Scanner(System.in);
        int i=1,contador;
        System.out.println("Digite la cantidad de terminos: ");
        contador=entrada.nextInt();
        do{
            System.out.println(i);
            i++;
        }while(i<=contador);
    }
}
