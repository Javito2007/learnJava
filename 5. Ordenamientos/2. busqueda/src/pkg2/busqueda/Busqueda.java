package pkg2.busqueda;
import javax.swing.JOptionPane;
public class Busqueda {
    public static void main(String[] args) {
        int arreglo[]={4,1,5,2,3};
        int dato;
        boolean band=false;
        dato = Integer.parseInt(JOptionPane.showInputDialog("Digite el numero a buscar: "));
        //Busqueda Secuencial
        int i=0;
        while(i<5&&band==false){
            if(arreglo[i]==dato){
                band=true;
            }
            i++;
        }
        if(band==false){
            JOptionPane.showMessageDialog(null, "No se encontro el numero");
        }else{
            JOptionPane.showMessageDialog(null, "El numero ha sido encontrado en la posicion: "+(i-1));
        }
    }   
}