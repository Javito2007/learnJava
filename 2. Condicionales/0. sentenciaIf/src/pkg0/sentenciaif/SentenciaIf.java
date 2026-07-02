package pkg0.sentenciaif;
import javax.swing.JOptionPane;
public class SentenciaIf {
    public static void main(String[] args) {
        /*La sentencia if:
            if(condicion){
                instruccion 1;
            }
            else{
                instruccion 2;
            }*/
        //operadores: == igual, != no igual, > mayor, < menor, >= mayor igual, <=menor igual;
        int numero, dato=5;
        numero=Integer.parseInt(JOptionPane.showInputDialog("Digite un numero: "));
        if(numero!=dato){
            JOptionPane.showMessageDialog(null, "El numero es diferente de 5");
        }else{
            JOptionPane.showMessageDialog(null, "El numero es 5");
        }
        
    }
    
}
