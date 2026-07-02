package pkg0.insercion;
import java.util.Scanner;
import javax.swing.JOptionPane;
public class Insercion {
    public static void main(String[] args) {
        /*Que es el ordenamiento por Insercion?
        Es una manera muy natural de ordenar para un ser humano, y puede usarse
        facilmente para ordenar un mazo de cartas numeradas en forma arbitraria.
        Requiere O(n^2) operaciones para ordenar una lisra de n elementos.
        Si (numeroIzq > numeroActual) {cambio}*/
        Scanner entrada = new Scanner(System.in);
        int arreglo[], nElementos, pos,aux;
        nElementos=Integer.parseInt(JOptionPane.showInputDialog("Digite numero de elementos: "));
        arreglo=new int[nElementos];
        System.out.print("Digite el arreglo: ");
        for(int i=0;i<nElementos;i++){
            System.out.print(i+1+". Digite numero: ");
            arreglo[i]=entrada.nextInt();
        }
        //Ordenamiento
        for(int i=0;i<nElementos;i++){
            pos=i;
            aux=arreglo[i];
            while((pos>0)&&(arreglo[pos-1]>aux)){
                arreglo[pos]=arreglo[pos-1];
                pos--;
            }
            arreglo[pos]=aux;
        }
        System.out.print("\nOrden ascendente: ");
        for(int i=0;i<nElementos;i++){
            System.out.print(arreglo[i]+" - ");
        }
        System.out.println("");
    }
}
