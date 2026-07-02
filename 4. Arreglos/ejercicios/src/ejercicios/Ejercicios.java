package ejercicios;

import java.util.Scanner;
import javax.swing.JOptionPane;


public class Ejercicios {
    public static void main(String[] args) {
        /*Ejercicio 1: Leer 5 numeros, guardalos en un arreglo y 
        mostrarlos en el mismo  orden introducido.
        Scanner entrada = new Scanner(System.in);
        float[] numeros=new float[5];
        System.out.println("Guardando los datos en el arreglo");
        for(int i=0;i<5;i++){
            System.out.print((i+1)+". Digite un numero: ");
            numeros[i]=entrada.nextFloat();                  
        }
        System.out.println("\nImprimir los elementos del arreglo: ");
        for(float i:numeros){
            System.out.println(i);
        }
        
        Ejercicio 2: Leer 5 números, guardalos en un arreglo y 
        mostrarlos en el orden inverso al introducido.
        Scanner entrada = new Scanner(System.in);
        float[] num = new float[5];
        System.out.println("Guardar datos en array: ");
        for(int i=0;i<5;i++){
            System.out.print((i+1)+". Digite numero: ");
            num[i]=entrada.nextFloat();
        }
        System.out.println("\nImprimir numeros: ");
        for(int i=num.length;i>0;i--){
            System.out.println("Numero: "+i);
        }
        
        Ejercicio 3: Leer 5 numeros por teclado, almacenarlos
        en un arreglo y a continuacion realizar la media de los
        numeros positivos, la media de los negativos y contar
        el numero de ceros.
        Scanner entrada = new Scanner(System.in);
        float[] numeros=new float[5];
        int conteo_neg=0,conteo_pos=0,conteo_ceros=0;
        float neg=0,pos=0;
        System.out.println("Guardando numeros en arrays: ");
        for(int i=0;i<5;i++){
            System.out.print((i+1)+". Digite numero: ");
            numeros[i]=entrada.nextFloat();
            if(numeros[i]<0){
                neg=neg+numeros[i];
                conteo_neg++;
            }else if(numeros[i]==0){
                conteo_ceros++;
            }else{
                pos=pos+numeros[i];
                conteo_pos++;
            }
        }
        System.out.println("Media de negativos: "+(neg/conteo_neg));
        System.out.println("Media de positivos: "+(pos/conteo_pos));
        System.out.println("Cantidad de ceros: "+conteo_ceros);
        
        Ejercicio 4: Leer 10 numeros enteros, guardarlos en un arreglo
        Debemos mostrarlos en el siguiente orden: el primero, el ultimo
        el segundo, el penultimo, el tercero, etc.
        Scanner entrada = new Scanner(System.in);
        int[] numeros=new int[10];
        System.out.println("Guardar numeros: ");
        for(int i=0;i<10;i++){
            System.out.print((i+1)+"° Digite numero: ");
            numeros[i]=entrada.nextInt();
        }
        System.out.println("imprimir arreglo: ");
        System.out.print(numeros[0]+", "+numeros[9]+", "+numeros[1]+", "+numeros[8]+", "+numeros[2]+", "+numeros[7]+", ");
        System.out.print(numeros[3]+", "+numeros[6]+", "+numeros[4]+", "+numeros[5]+".");
        
        Ejercicio 5: Leer por teclado dos tablas de 10 numeros enteros y
        mezclarlas en una tercera de la forma: el 1° de A, el 1° de B, el 2 de
        A, el 2 de B, etc.
        String[] tabla1,tabla2,tabla3;
        tabla1=new String[10];
        tabla2=new String[10];
        tabla3=new String[10];
        JOptionPane.showMessageDialog(null, "Guardar tabla 1 y 2: ");
        for(int i=0;i<10;i++){
            tabla1[i]=JOptionPane.showInputDialog((i+1)+". Numero tabla 1: ");
        }
        for(int i=0;i<10;i++){
            tabla2[i]=JOptionPane.showInputDialog((i+1)+". Numero tabla 2: ");
        }
        for(int i=0;i<10;i++){
            tabla3[i]=tabla1[i]+tabla2[i];
        }
        System.out.println("Tabla 3: ");
        for(String i:tabla3){
            System.out.println(i);
        }
        
        Ejercicio 6: Leer los datos correspondientes a dos tablas de 12 elementos
        numericos, y mezclarlos en una tercera de la forma: 3 de la tabla A, 3
        de la B, otros 3 de A, otros 3 de la B, etc.
        String[] tabla1,tabla2,tabla3;
        String a,b,c;
        int k=0;
        tabla1=new String[12];
        tabla2=new String[12];
        tabla3=new String[12];
        a="";b="";c="";
        JOptionPane.showMessageDialog(null, "Tabla 1");
        for(int i=0;i<12;i++){
            tabla1[i]=JOptionPane.showInputDialog((i+1)+". numero: ");
        }
        JOptionPane.showMessageDialog(null, "Tabla 2");
        for(int i=0;i<12;i++){
            tabla2[i]=JOptionPane.showInputDialog((i+1)+". numero: ");
        }
        while(k<12){
            for(int i=k;i<3;i++){
                a=a+" "+tabla1[i];
                b=b+" "+tabla2[i];
            }
        }
        //Alejandra puedes creer que no pude resolver esto, asi que te lo dejo.
        
        Ejercicio 7: Leer por teclado una serie de 10 numeros enteros. La aplicacion
        debe indicarnos si los numeros estan ordenados de forma creciente, decreciente,
        o si estan desordenados.
        Ejemplo:
            Creciente 123456
            Decrecien 654321
            Desordena 254864
            Igualitar 222222
        Scanner entrada = new Scanner(System.in);
        int arreglo[]=new int[10];
        boolean creciente=false,decreciente=false;
        System.out.println("Llenar el arreglo: ");
        for(int i=0;i<10;i++){
            System.out.print((i+1)+". Numero: ");
            arreglo[i]=entrada.nextInt();
        }
        for(int i=0;i<9;i++){
            if(arreglo[i]<arreglo[i+1]){
                creciente=true;
            }
            if(arreglo[i]>arreglo[i+1]){
                decreciente=true;
            }
        }
        if(creciente==true && decreciente==false){
            System.out.println("El arreglo esta en forma creciente");
        }else if(creciente==false && decreciente==true){
            System.out.println("El arreglo esta en forma decreciente");
        }else if(creciente==true && decreciente==true){
            System.out.println("El arreglo esta desordenado");
        }else if(creciente==false && decreciente==false){
            System.out.println("El arreglo es igual");
        }
        
        Ejercicio 8: Diseñar una aplicacion que declare una tabla de 10 elementos
        enteros. Leer mediante el teclado 8 numeros. Despues se debe pedir un
        numero y una posicion, insertalo en la posicion indicada, desplazando 
        los que esten detras.
        Scanner entrada = new Scanner(System.in);
        int[] numeros=new int[10];
        int pos;
        System.out.println("Digitar tabla");
        for(int i=0;i<8;i++){
            System.out.print((i+1)+". Numero: ");
            numeros[i]=entrada.nextInt();
        }
        System.out.print("Ingresar posicion 1-10: ");
        pos=entrada.nextInt();
        if((pos>=1)&&(pos<=10)){
            pos=pos-1;
            numeros[pos]=numeros[pos+1];
            System.out.print("Ingresar numero: ");
            numeros[pos]=entrada.nextInt();
        }else{
            System.out.println("Rango no permitido. ");
        }
        for(int i:numeros){
            System.out.println(i);
        }
        
        Ejercicio 9: Crear un programa que lea por teclado una tabla de 10 numeros enteros
        y la desplace una posicion hacia abajo: el primero pasa a ser el segundo
        el segundo pasa a ser el tercero y asi sucesivamente. El ultimo pasa a 
        ser el primero.
        Scanner entrada = new Scanner(System.in);
        int[] numeros=new int[10];
        int ultimo;
        System.out.println("Llenar arreglo: ");
        for(int i=0;i<10;i++){
            System.out.print((i+1)+". Dato: ");
            numeros[i]=entrada.nextInt();
        }
        System.out.println("-------TABLA-------");
        for(int j:numeros){
            System.out.print((j)+" ");
        }
        ultimo=numeros[9];
        for(int i=8;i>=0;i--){
            numeros[i+1]=numeros[i];
        }
        numeros[0]=ultimo;
        System.out.println("\n----TABLA MODIFICADA----");
        for(int i:numeros){
            System.out.print((i)+" ");
        }System.out.println("\n");
        
        Ejercicio 10: Crear un programa que lea por teclado una tabla de 10 numeros
        enteros y desplace N posiciones en el arreglo (N es digitado por el usuario).
        
        Ejercicio 11: Leer 5 elementos numericos que se introduciran ordenados de 
        forma creciente. estos los guardaremos en una tabla de tamaño 10. Leer un numero
        N, e insertarlo en el lugar adecuado para que la tabla continue ordenada.
        
        Ejercicio 12: Leer por teclado una tabla de 10 elementos numericos enteros y 
        una posicion (entre 0 y 9). Eliminar el elemento situado en la posicion dada
        sin dejar huecos.
        
        Ejercicio 13: Leer 10 enteros en una tabla. Guardar en otra tabla los elementos pares
        de la primera, y a continuacion los elementos impares.
        
        Ejercicio 14: Leer dos series de 10 enteros, que estaran ordenados }
        crecientemente. Copiar (fusionar) las dos tablas en una tercera, de 
        forma que sigan ordenados.
        
        Ejercicio 15: Leer 10 enteros ordenados crecientemente. Leer N y buscarlos
        en la tabla. Se debe mostrar la posicion en que se encuentra. Si
        no está, indicarlo con un mensaje
        
        Ejercicio 16: Queremos desarrollar una aplicacion que nos ayude a gestionar
        las notas de un centro educativo. Cada grupo (o clase) esta compuesto
        por 5 alumnos. Se pide leer las notas del primer, segundo y tercer 
        trimestre de un grupo. Debemos mostrar al final: la nota media del grupo
        en cada trimestre, y la media del alumno que se encuentra en la posicion
        N (N se lee por teclado).*/  
    } 
}
