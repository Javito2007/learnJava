package ejercicios;

import java.util.Scanner;
import javax.swing.JOptionPane;

public class Ejercicios {
    public static void main(String[] args) {
        /*Ejercicio 1: Leer un numero y mostrar su cuadrado,
        repetir el proceso hasta que se intorduzca un numero 
        negativo.
        int numero, cuadrado;
        numero=Integer.parseInt(JOptionPane.showInputDialog("Digite un numero: "));
        while(numero>=0){
            cuadrado=(int)Math.pow(numero, 2);
            JOptionPane.showMessageDialog(null, "El numero "+numero+" elevado al cuadrado es: "+cuadrado);
            numero=Integer.parseInt(JOptionPane.showInputDialog("Digite otro numero: "));
        }
        
        Ejercicio 2: Leer un numero e indicar si es positivo o negativo
        El proceso se repetira hasta que se introduzca un 0.
        int numero;
        numero=Integer.parseInt(JOptionPane.showInputDialog("Digite un numero "));
        do{
            if(numero>0){
                JOptionPane.showMessageDialog(null, "El numero es positivo.");
            }else if(numero<0){
                JOptionPane.showMessageDialog(null, "El nuemro es negativo");
            }
            numero=Integer.parseInt(JOptionPane.showInputDialog("Digite otro numero "));
        }while(numero!=0);
        
        Ejercicio 3: Leer numeros hasta que se introduzca un 0.
        Para cada uno indicar si es par o impar.
        int num;
        num=Integer.parseInt(JOptionPane.showInputDialog("Digite un numero: "));
        do{
            if ((num%2)==0){
                JOptionPane.showMessageDialog(null, "Es par");
            }else{
                JOptionPane.showMessageDialog(null, "Es impar");
            }
            num=Integer.parseInt(JOptionPane.showInputDialog("Digite otro numero: "));
        }while(num!=0);
        
        Ejercicio 4: Pedir numeros hasta que se teclee uno
        negativo, y mostrar cuantos numeros se han introducido.
        Scanner entrada = new Scanner(System.in);
        int num, i=1;
        System.out.println("Digite un numero: ");
        num=entrada.nextInt();
        while(num>=0){
            i=i+1;
            System.out.println("Digite otro numero: ");
            num=entrada.nextInt();
        }
        System.out.println("numero ingresados: "+i);
        
        Ejercicio 5: Realizar un juego para adivinar un numero.
        Para ello generar un numero aleatorio entre 0-100, y
        luego ir pidiendo numeros indicando "es mayor" o "es 
        menor" segun sea mayor o menor con respecto a N. El 
        proceso termina cuando el usuario acierta y mostrar
        el numero de intentos.
        int numero, contador=0,aleatorio;
        aleatorio=(int)(Math.random()*100);//genera un numero aleatorio entre 0-100
        do{
            numero=Integer.parseInt(JOptionPane.showInputDialog("Digite un numero: "));
            if (aleatorio>numero){
                System.out.println("Digite un numero mayor");
            }else{
                System.out.println("Digite un numero menor");
            }
            contador++;
        }while(numero!=aleatorio);
        System.out.println("\nGenial!! Adivinaste el numero en: "+contador+" intentos");
        
        Ejercicio 6: Pedir numeros hasta que se teclee un 0, 
        mostrar la suma de todos los numeros introducidos.
        Scanner entrada = new Scanner(System.in);
        int num, i=0;
        System.out.println("Ingresar un numero: ");
        num=entrada.nextInt();
        while(num!=0){
            i=i+num;
            System.out.println("Ingresar otro numero: ");
            num=entrada.nextInt();            
        }
        System.out.println("La sumatoria es: "+i);
        
        Ejercicio 7: Pedir numeros hasta que se introduzca uno 
        negativo, y calcular la media.
        int numero,elementos=0,suma=0;
        float media;
        numero=Integer.parseInt(JOptionPane.showInputDialog("Digite un numero: "));
        while(numero>=0){
            suma+=numero;
            elementos++;
            numero=Integer.parseInt(JOptionPane.showInputDialog(""));
        }
        if(elementos==0){
            System.out.println("Error! La division entre 0 no exite");
        }else{
            media=(float)suma/elementos;
            System.out.println("La media es: "+media);
        }
        
        Ejercico 8: Pedir un numero N, y mostrar todos los 
        numeros del 1 al N.
        int num, i=1;
        num=Integer.parseInt(JOptionPane.showInputDialog("Digite un numero:"));
        while(i<=num){
            System.out.println(i);
            i++;
        }
        
        Ejercicio 9: Escribir todos los numeros del 100 al 0
        de 7 en 7.
        for(int i=100;i>=0;i-=7){
            System.out.println(i);
        }
        
        Ejercicio 10: Pedir 10 numeros y escribir la suma total.
        int suma=0, num;
        for(int i=1;i<=10;i++){
            num=Integer.parseInt(JOptionPane.showInputDialog("Digite un numero: "));
            suma=suma+num;
        }
        System.out.println("la suma es: "+suma);
        
        Ejercicio 11: Diseñar un programa que muestre el 
        producto de los 10 primeros numeros impares.
        long producto=1;
        for(int i=1;i<=20; i +=2){
            producto=producto*i;
        }
        System.out.println("El prodcuto es: "+producto);
        
        Ejercicio 12: Pedir un numero y calcular su factorial.
        N! = 1*2*3*...*N 
        Scanner entrada = new Scanner(System.in);
        int num, i=1;
        float prod=1;
        System.out.print("Digite un numero: ");
        num=entrada.nextInt();
        while(i<=num){
            prod=prod*i;
            i++;
        }
        System.out.println("El factorial es: "+prod);
        
        Ejercicio 13: Pedir 10 numeros mostrar la media de los
        numeros positivos, la media de los numeros negativos y
        la cantidad de ceros.
        int numero,suma_pos=0,conteo_pos=0,suma_neg=0,conteo_neg=0,conteo_ceros=0;
        float media_pos,media_neg;
        for(int i=1;i<=10;i++){
            numero=Integer.parseInt(JOptionPane.showInputDialog("Digite un numero: "));
            if(numero==0){
                conteo_ceros++;
            }else if(numero>0){
                suma_pos +=numero;
                conteo_pos++;
            }else{
                suma_neg += numero;
                conteo_neg++;
            }
        }
        if (conteo_pos == 0){
            System.out.println("No se puede sacar la media de los positivos");
        }else{
            media_pos = (float)suma_pos/conteo_pos;
            System.out.println("La media de los numeros positivos es: "+media_pos);
        }
        if(conteo_neg==0){
            System.out.println("No se puede sacar la media de los negativos");
        }else{
            media_neg=(float)suma_neg/conteo_neg;
            System.out.println("La media de los negativos es: "+media_neg);
        }
        System.out.println("La cantidad de ceros es: "+conteo_ceros);
        
        Ejercicio 14: Pedir 10 sueldos. Mostrar su suma y cuantos hay mayores
        de $1000.
        Scanner entrada = new Scanner(System.in);
        int num, contador=0,suma=0;
        for(int i=1;i<=10;i++){
            System.out.print("Digite un sueldo: ");
            num=entrada.nextInt();
            if(num>1000){
                contador++;
                suma=suma+num;
            }else{
                suma=suma+num;
            }
        }
        System.out.println("La suma es: "+suma);
        System.out.println("Sueldos mayores a 1000: "+contador);
        
        Ejercicio 15: Dadas las edades y alturas de 5 alumnos, mostrar la edad
        y la estatura media, la cantidad de alumnos mayores de 18 años, y la 
        cantidad de alumnos que miden mas de 1.75
        int edad, sumaEdad=0,conteoMayor18=0, conteoMayor175=0;
        float altura, sumaAltura=0,mediaEdad,mediaAltura;
        for(int i=1;i<=5;i++){
            edad = Integer.parseInt(JOptionPane.showInputDialog("Alumno "+i+"\nDigite su edad: "));
            altura=Float.parseFloat(JOptionPane.showInputDialog("Alumno "+i+"\nDigite su altura: "));
            sumaEdad+=edad;
            sumaAltura+=altura;
            if(edad>18){
                conteoMayor18++;
            }
            if(altura>1.75){
                conteoMayor175++;
            }
        }
        mediaEdad=(float)sumaEdad/5;
        mediaAltura=(float)sumaAltura/5;
        System.out.println("La edad promedio es: "+mediaEdad);
        System.out.println("La altura promedio es: "+mediaAltura);
        System.out.println("Cantidad de alumnos mayores a 18 años: "+conteoMayor18);
        System.out.println("Cantidad de alumnos que miden mas de 1.75: "+conteoMayor175);
        
        Ejercicio 16: Pide un numero (que debe estar entre 0 y 10) y mostrar
        la tabla de multiplicar de dicho numero.
        Scanner entrada = new Scanner(System.in);
        int numero;
        System.out.print("Digite un numero entre 0 y 10: ");
        numero=entrada.nextInt();
        if((numero>=0)&&(numero<=10)){
            System.out.println("Tabla de Multiplicar de "+numero);
            for(int i=1;i<=10;i++){
                System.out.println(numero+"*"+i+"="+(numero*i));
            }
        }else{
            System.out.println("Numero invalido...");
        }
        
        Ejercicio 17: Una empresa que se dedica a la venta de desinfectantes
        necesita un programa para gestionar las facturas. En cada factura figura
        el codigo del articulo, la cantidad vendida en litros y el precio por
        litro. Se pide de 5 facturas introducidas: Facturacion total, cantidad 
        en litros vendidos del articulo 1 y cuantas facturas se emitieron de
        mas de $600.
        int codigo, litros,litrosArticulo1=0,conteoMas600=0;
        float precioLitro,importeFactura,facturacionTotal=0;
        for (int i=1;i<=5;i++){
            codigo=Integer.parseInt(JOptionPane.showInputDialog("Articulo N"+i+"\nDigite el codigo: "));
            litros=Integer.parseInt(JOptionPane.showInputDialog("Articulo N"+i+"\nDigite Litros: "));
            precioLitro=Float.parseFloat(JOptionPane.showInputDialog("Articulo N"+i+"\nDigite precio Litros: "));
            importeFactura=(float)litros*precioLitro;
            facturacionTotal+=importeFactura;
            if (codigo ==1){
                litrosArticulo1+=litros;
            }
            if(importeFactura>600){
                conteoMas600++;
            }
        }
        System.out.println("Resumen de ventas");
        System.out.println("Facturacion total: "+facturacionTotal);
        System.out.println("Cantidad en litros vendidos del articulo 1: "+litrosArticulo1);
        System.out.println("Cantidad de facturas mayores a $600: "+conteoMas600);
        
        Ejercicio 18: Hacer unas modificaciones al ejercicio anterior suponiendo
        que no se introduce el precio por litro. Solo existen tres productos con
        precios:
            1-0.60 $/litro
            2-3.00 $/litro
            3-1.25 $/litro.
        
        Ejercicio 19: Dadas 6 notas, escribir la cantidad de alumnos aprobados,
        condicionados (=4) y suspensos.
        float nota;
        int aprobados=0,condicionado=0,suspensos=0;
        for (int i=1;i<=6;i++){
            do{
                nota=Float.parseFloat(JOptionPane.showInputDialog("Digite una notra entre 0-10: "));
            }while(nota<0||nota>10);
            if(nota==4){
                condicionado++;
            }else if(nota>=5){
                aprobados++;
            }else{
                suspensos++;
            }
        }
        System.out.println("Cantidad de aprobados: "+aprobados);
        System.out.println("Cantidad de condicionados: "+condicionado);
        System.out.println("Cantidad de suspensos: "+suspensos);
        
        Ejercicio 20: Pedir un numero N, introducir N sueldos, y mostrar el 
        sueldo maximo.
        int num;
        float sueldo, max=0;
        num=Integer.parseInt(JOptionPane.showInputDialog("Numero de sueldos a ingresar:"));
        for(int i=1;i<=num;i++){
            sueldo=Float.parseFloat(JOptionPane.showInputDialog("Ingresar sueldo: "));
            if(sueldo>max){
                max=sueldo;
            }
        }
        JOptionPane.showMessageDialog(null, "Sueldo maximo: $"+max);
        
        Ejercicio 21: Pedir 10 numreos, y mostrar al final si se ha introducido
        algun negativo.
        Scanner entrada = new Scanner(System.in);
        int num,conteo_neg=0;
        for(int j=1;j<=10;j++){
            System.out.print("Ingresar numero: ");
            num=entrada.nextInt();
            if(num<0){
                conteo_neg++;
            }
        }
        if(conteo_neg==0){
            System.out.println("Adios.");
        }else{
            System.out.println("Se ha ingresado '"+conteo_neg+"' numeros negativos");
        }
        
        Ejercicio 22: Pedir 5 calificaciones de alumnos y decir al final si hay
        algun suspenso.
        float nota;
        int suspenso=0;
        for(int i=1;i<=5;i++){
            nota=Float.parseFloat(JOptionPane.showInputDialog("Ingresar nota: "));
            if(nota<6){
                suspenso++;
            }
        }
        if(suspenso==0){
            JOptionPane.showMessageDialog(null, "No hay suspendidos.");
        }else{
            JOptionPane.showMessageDialog(null, "Hay "+suspenso+" alumnos suspendidos.");
        }*/
    } 
}