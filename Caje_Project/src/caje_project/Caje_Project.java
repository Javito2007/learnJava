package caje_project;

import javax.swing.JOptionPane;

public class Caje_Project {
    public static void main(String[] args) {
        //Esto es un cajero o las bases de un cajero que puede ingresar
        //articulos y cobrarlos.
        
        //Variables de registro
        String articulo[]=null;
        float precio[]=null;
        int codigo_barra[]=null;
        int nElementos=0,opc;
        //Variables de cobro
        String impresion;
        int codigo;
        float total;
        //Ciclo que selecciona desicion.
        do{
            JOptionPane.showMessageDialog(null, "Bienvenidos");
            opc=Integer.parseInt(JOptionPane.showInputDialog("Seleccione operacion:\n1. Registrar articulos\n2. Cobrar\n3. Salir"));
            switch (opc){
                case 1:
                    nElementos=Integer.parseInt(JOptionPane.showInputDialog("Numero de articulos: "));
                    articulo=new String[nElementos];
                    precio=new float[nElementos];
                    codigo_barra=new int[nElementos];                    
                    for(int i=0;i<nElementos;i++){
                        articulo[i]=JOptionPane.showInputDialog((i+1)+"Nombre de articulo: ");
                        precio[i]=Float.parseFloat(JOptionPane.showInputDialog((i+1)+"Precio de articulo: "));
                        codigo_barra[i]=Integer.parseInt(JOptionPane.showInputDialog((i+1)+"Codigo de barra de articulo: "));
                    }
                    break;
                case 2:
                    if(articulo!=null && articulo.length >0){
                        codigo = 0;
                        impresion="";
                        total=0;
                        while(codigo!=3){
                            codigo=Integer.parseInt(JOptionPane.showInputDialog("Ingresar el codigo de barra.\n1. pagar\n2. Imprimir precios\n3. Cancelar compra"));
                            boolean encontrado =false;
                            for(int i=0;i<codigo_barra.length;i++){
                                if(codigo==codigo_barra[i]){
                                    total=total+precio[i];
                                    impresion=impresion+"-"+articulo[i]+"\t\t"+precio[i]+"\n";
                                    encontrado=true;
                                    break;
                                }
                            }
                            if(!encontrado && (codigo != 1) && (codigo != 2)&& (codigo != 3)){
                                JOptionPane.showMessageDialog(null, "Articulo no encontrado.");
                            }
                            switch(codigo){
                                case 1:
                                    JOptionPane.showMessageDialog(null, "Pago con exito.");
                                    JOptionPane.showMessageDialog(null, "Art"+"   "+"Precio\n"+impresion+"Total: \tQ."+total);
                                    codigo=3;
                                    break;
                                case 2:
                                    System.out.println("Articulo       Precio (Q)     Codigo");
                                    for(int i=0;i<articulo.length;i++){
                                        System.out.println(articulo[i]+"  "+precio[i]+"   "+codigo_barra[i]);
                                    }
                                    break;
                                case 3:
                                    break;
                            }
                        }                        
                    }else{
                        JOptionPane.showMessageDialog(null, "No se puede realizar compra");
                    }
                    break;
                case 3:
                    JOptionPane.showMessageDialog(null, "Gracias por usar el sistema.");
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Volver a intentar");
                    break;
            }
        }while(opc!=3);
    }    
}