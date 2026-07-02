package pkg2.ciclofor;

import java.util.Scanner;

public class CicloFor {
    public static void main(String[] args) {
        /*Ciclo for
        
        for(inicializacion;condicion;aumento o decremento){
            instrucciones;
        }
        for(int i=1;i<=10;i++){
            System.out.println(i);
        }
        for(int i=10; i>=1; i--){
            System.out.println(i);
        }*/
        Scanner entrada = new Scanner(System.in);
        int contador;
        System.out.println("DIgite la cantidad de numeros: ");
        contador=entrada.nextInt();
        for(int i=1; i<=contador; i++){
            System.out.println(i);
        }
    }
}
