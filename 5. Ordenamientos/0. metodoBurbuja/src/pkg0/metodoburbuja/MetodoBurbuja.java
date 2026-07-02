package pkg0.metodoburbuja;
import java.util.Scanner;
import javax.swing.JOptionPane;
public class MetodoBurbuja {
    public static void main(String[] args) {
        /*Que es el metodo burbuja?
        Es un sencillo algoritmo. Funciona revisando cada elemento de la lista
        que va a ser ordenada con el siguiente.
        si numeroActual > numeroSiguiente (cambio)*/
        Scanner entrada = new Scanner(System.in);
        int arreglo[], nElementos,aux;
        nElementos=Integer.parseInt(JOptionPane.showInputDialog("Digite la cantidad de elementos del arreglo"));
        arreglo=new int[nElementos];
        for(int i=0;i<nElementos;i++){
            System.out.print((i+1)+". Digite: ");
            arreglo[i]=entrada.nextInt();
        }
        //Metodo burbuja
        for(int i=0;i<(nElementos-1);i++){
            for(int j=0;j<(nElementos-1);j++){
                if(arreglo[j]>arreglo[j+1]){
                    aux=arreglo[j];
                    arreglo[j]=arreglo[j+1];
                    arreglo[j+1]=aux;
                }
            }
        }
        //Mostrar el arreglo
        System.out.println("\n----ARRAY MODIFICADO----");
        for(int i:arreglo){
            System.out.print(i+" ");
        }
        System.out.println("\n----ARRAY DECRECIENTE----");
        for(int i=(arreglo.length-1);i>=0;i--){
            System.out.print(arreglo[i]+" ");
        }
        System.out.print("\n");        
    }
}