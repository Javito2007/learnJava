package ejercicios;

import javax.swing.JOptionPane;

public class Ejercicios {
    public static void main(String[] args) {
        /*Ejercicio 1: Hacer un programa que lea un numero entero
        y muestre si el numero es multiplo de 10.
        int numero;
        numero=Integer.parseInt(JOptionPane.showInputDialog("Digite un numero entero: "));
        if(numero%10 == 0){
            JOptionPane.showMessageDialog(null, "El numero "+numero+"es multiplo de 10");
        }else{
            JOptionPane.showMessageDialog(null, "El numero no es multiplo de 10");
        }
        
        Ejercicio 2: Pedir dos numero y decir cual es el mayor o 
        si son iguales.
        float num1, num2;
        num1=Float.parseFloat(JOptionPane.showInputDialog("Digite un número: "));
        num2=Float.parseFloat(JOptionPane.showInputDialog("Digite otro numero: "));
        if(num1>num2){
            JOptionPane.showMessageDialog(null, num1+" es mayor que "+num2);
        }else if(num2>num1){
            JOptionPane.showMessageDialog(null, num2+" es mayor que "+num1);
        } else {
            JOptionPane.showMessageDialog(null, "Ambos numeros son iguales");
        }
        
        Ejercicio 3: Hacer un programa que lea un caracter por teclado y 
        compruebe si es una letra mayuscula.
        char letra;
        letra = JOptionPane.showInputDialog("Digite una letra: ").charAt(0);
        if(Character.isUpperCase(letra)){
            JOptionPane.showMessageDialog(null, "Es una letra mayuscula");
        }else{
            JOptionPane.showMessageDialog(null, "Es una letra minuscula");
        }
        
        Ejercicio 4: En megaplaza se hace un 20% de descuento a los clientes
        cuya compra supere los $300. ¿cual sera la cantidad que pagara una 
        persona por su compra?
        float compra, descuento;
        compra=Float.parseFloat(JOptionPane.showInputDialog("Ingresar monto de compra: "));
        descuento=compra*0.2f;
        if(compra>300){
            JOptionPane.showMessageDialog(null, "Monto final: "+(compra-descuento));
        }else{
            JOptionPane.showMessageDialog(null, "Monto final: "+compra);
        }
        
        Ejercicio 5: Un obrero necesita calcular su salario semanal, el cual se
        obtiene de la siguiente manera:
        - Si trabaja 40hr o menos se le paga $16 por hora
        - Si trabaja mas de 40hr se le paga $16 por cada uno de las primeras 40hr
          y $20 por cada hora extra.
        int horas, extra;
        horas=Integer.parseInt(JOptionPane.showInputDialog("Ingresar horas trabajadas: "));
        if(horas>=40){
            int pago=40*16;
            extra=(horas-40)*20;
            JOptionPane.showMessageDialog(null, "Horas trabajadas: "+horas+"\nSueldo: "+(pago+extra));
        }else{
            JOptionPane.showMessageDialog(null, "Horas trabajadas: "+horas+"\nSueldo: "+(horas*16));
        }
        
        Ejercicio 6: Hacer un programa que tome dos numeros y diga si ambos son 
        pares o impares.
        int num1, num2;
        num1=Integer.parseInt(JOptionPane.showInputDialog("Digite un numero: "));
        num2=Integer.parseInt(JOptionPane.showInputDialog("Digite otro numero: "));
        if((num1%2==0)&&(num2%2==0)){
            JOptionPane.showMessageDialog(null, "Ambos numeros son pares");
        }else if((num1%2!=0)&&(num2%2!=0)){
            JOptionPane.showMessageDialog(null, "Ambos son impares");
        }else{
            JOptionPane.showMessageDialog(null, "Hay un numero par y otro impar");
        }
        
        Ejercicio 7: Pedir tres numeros y mostrarlo ordenados de mayor a menor
        float num1, num2, num3;
        num1=Float.parseFloat(JOptionPane.showInputDialog("Ingresar 1 numero: "));
        num2=Float.parseFloat(JOptionPane.showInputDialog("Ingresar 2 numero: "));
        num3=Float.parseFloat(JOptionPane.showInputDialog("Ingresar 3 numero: "));
        if ((num1>num2)&&(num2>num3)){
            JOptionPane.showMessageDialog(null, "Orden: "+num1+"-"+num2+"-"+num3);
        }else if((num1>num3)&&(num3>num2)){
            JOptionPane.showMessageDialog(null, "Orden: "+num1+"-"+num3+"-"+num2);
        }else if((num2>num1)&&(num1>num3)){
            JOptionPane.showMessageDialog(null, "Orden: "+num2+"-"+num1+"-"+num3);
        }else if((num2>num3)&&(num3>num1)){
            JOptionPane.showMessageDialog(null, "Orden: "+num2+"-"+num3+"-"+num1);
        }else if((num3>num1)&&(num1>num2)){
            JOptionPane.showMessageDialog(null, "Orden: "+num3+"-"+num1+"-"+num2);
        }else{
            JOptionPane.showMessageDialog(null, "Orden: "+num3+"-"+num2+"-"+num1);
        }
        
        Ejercicio 8: Pedir un numero entre 0 y 99,999 y decir cuantas cifras
        tiene.
        int num;
        num=Integer.parseInt(JOptionPane.showInputDialog("Digite un numero entero de 0-99,999: "));
        if ((num>=0)&&(num<10)){
            JOptionPane.showMessageDialog(null, "El numero tiene 1 digito");
        }else if(num>9&&num<100){
            JOptionPane.showMessageDialog(null, "El numero tiene 2 digitos");
        }else if(num>99&&num<1000){
            JOptionPane.showMessageDialog(null, "El numero tiene 3 digitos");
        }else if(num>999&&num<10000){
            JOptionPane.showMessageDialog(null, "El numero tiene 4 digitos");
        }else if(num>9999&&num<100000){
            JOptionPane.showMessageDialog(null, "El numero tiene 5 digitos");
        }else{
            JOptionPane.showMessageDialog(null, "El numero no esta en el rango");
        }
        
        Ejercicio 9: Pedir el dia, mes y año de una fecha e indicar si la fecha es
        correcta. Suponiendo que todos los mese son de 30
        int dia, mes, año;
        dia=Integer.parseInt(JOptionPane.showInputDialog("Ingresar Día: "));
        mes=Integer.parseInt(JOptionPane.showInputDialog("Ingresar Mes: "));
        año=Integer.parseInt(JOptionPane.showInputDialog("Ingresar Año: "));
        if (dia>=1&&dia<=30){
            if(mes>=1&&mes<=12){
                if(año!=0){
                    JOptionPane.showMessageDialog(null, "Fecha correcta");
                }else{
                    JOptionPane.showMessageDialog(null, "Fecha, año incorrecto");
                }
            }else{
                JOptionPane.showMessageDialog(null, "La fecha es incorrecta, mes");
            }
        }else{
            JOptionPane.showMessageDialog(null, "La fecha es incorecta, dia");
        }
        
        Ejercicio 10: Pedir el día, mes y año de una fecha e indicar si la fecha
        es correcta. Con meses de 28, 30 y 31 días. Sin años bisiestos.
        int dia, mes, año;
        dia=Integer.parseInt(JOptionPane.showInputDialog("Día: "));
        mes=Integer.parseInt(JOptionPane.showInputDialog("Mes: "));
        año=Integer.parseInt(JOptionPane.showInputDialog("Año: "));
        if((mes==2)){
            if((dia>=1)&&(dia<=28)){
                JOptionPane.showMessageDialog(null, "Fecha Correcta");
            }else{
                JOptionPane.showMessageDialog(null, "Fecha Incorrecta");
            }
        }else if((mes==4)||(mes==6)||(mes==9)||(mes==11)){
            if((dia>=1)&&(dia<=30)){
                JOptionPane.showMessageDialog(null, "Fecha Correcta");
            }else{
                JOptionPane.showMessageDialog(null, "Fecha Incorrecta");
            }
        }else if((mes==1)||(mes==3)||(mes==5)||(mes==7)||(mes==8)||(mes==10)||(mes==12)){
            if((dia>=1)&&(dia<=31)){
                JOptionPane.showMessageDialog(null, "Fecha Correcta");
            }else{
                JOptionPane.showMessageDialog(null, "Fecha Incorrecta");
            } 
        }else{
            JOptionPane.showMessageDialog(null, "Fecha Incorrecta");
        }
        
        Ejercicio 11: Construir un programa que simule el funcionamiento de una
        calculadora que puede realizar las cuatro operaciones aritmeticas basicas
        (suma, resta, producto y division) con valores numericos enteros. El usuario
        debe especificar la operacion con el prier caracter del primer parametro
        de la linea de comandos: S o s para suma, R o r para la resta,  P, p, M
        o m para el producto y D o d para la division.
        int num1, num2;
        char opc;
        num1=Integer.parseInt(JOptionPane.showInputDialog("numero 1: "));
        num2=Integer.parseInt(JOptionPane.showInputDialog("numero 2: "));
        JOptionPane.showMessageDialog(null, "\nS,s suma\nR,r Resta\nP,p,M,m multi\nD,d div");
        opc=JOptionPane.showInputDialog("Ingresar operacion: ").charAt(0);
        if ((opc=='s')||(opc=='S')){
            JOptionPane.showMessageDialog(null, "La suma es: "+(num1+num2));
        }else if((opc=='R')||(opc=='r')){
            JOptionPane.showMessageDialog(null, "La resta es: "+(num1-num2));
        }else if((opc=='P')||(opc=='p')||(opc=='M')||(opc=='m')){
            JOptionPane.showMessageDialog(null, "La multi es: "+(num1*num2));
        }else if((opc=='D')||(opc=='d')){
            JOptionPane.showMessageDialog(null, "La div es: "+(num1/num2));
        }
        Ejercicio 12: Pedir una nota de 0 a 10 y mostrarla de la forma 
        insuficiente, sufieciente, bien, notable y sobresaliente.
        int nota=Integer.parseInt(JOptionPane.showInputDialog("Ingresar Nota: "));
        if (nota<6){
            JOptionPane.showMessageDialog(null, "Insuficiente");
        }else if(nota==6){
            JOptionPane.showMessageDialog(null, "Suficiente");
        }else if(nota==7){
            JOptionPane.showMessageDialog(null, "Bien");
        }else if(nota==8||nota==9){
            JOptionPane.showMessageDialog(null, "Notable");
        }else if(nota==10){
            JOptionPane.showMessageDialog(null, "Sobresaliente");
        }else{
            JOptionPane.showMessageDialog(null, "Nota incorecta.");
        }
        
        Ejercicio 13: Hacer un programa que simule un cajero automatico con un
        saldo inicial de 1000 Dolares, con el siguiente menú de opciones:
        1. Ingresar dinero a la cuenta
        2. Retirar dinero de la cuenta
        3. Salir
        int opc;
        float sI=1000f,sF,iDinero;
        JOptionPane.showMessageDialog(null, "Bienvenido\nOperacion a realizar: \n1. Ingresar Dinero\n2. Retirar Dinero\n3.Salir");
        opc=Integer.parseInt(JOptionPane.showInputDialog("Seleccione la operacion a realizar: "));
        switch(opc){
            case 1:
                iDinero=Float.parseFloat(JOptionPane.showInputDialog("Ingresar monto: "));
                sF=sI+iDinero;
                JOptionPane.showMessageDialog(null, "Procesando Transacción...\nTransacción completada =)");
                JOptionPane.showMessageDialog(null, "Monto anterior: "+sI+"\nMonto Ingresado: "+iDinero+"\nMonto actual: "+sF);
                break;
            case 2:
                iDinero=Float.parseFloat(JOptionPane.showInputDialog("Ingresar monto: "));
                if(iDinero<=sI){
                    sF=sI-iDinero;
                    JOptionPane.showMessageDialog(null, "Procesando Transacción...\nTransacción completada =)");
                    JOptionPane.showMessageDialog(null, "Monto anterior: "+sI+"\nMonto Ingresado: "+iDinero+"\nMonto actual: "+sF);                 
                }else{
                    JOptionPane.showMessageDialog(null, "Lo sentimos, saldo insuficiente para realizar transaccion...");
                }
                break;
            case 3:
                JOptionPane.showMessageDialog(null, "Adios...");
                break;
            default:
                JOptionPane.showMessageDialog(null, "Opción incorrecta, vuelve a intentarlo...");
                break;
        }
        
        Ejercicio 14: Hacer un programa que pase de Kg a otra unidad de medida
        de masa, mostrar en pantalla un menú con las opciones posibles.*/
        int opc;
        float kg, g=1000f, slug=0.0685f, fin;
        kg=Float.parseFloat(JOptionPane.showInputDialog("Ingresar medida en kg: "));
        JOptionPane.showMessageDialog(null, "Convertir a:\n1. Gramos (g)\n2. Slug");
        opc=Integer.parseInt(JOptionPane.showInputDialog("Ingresar opción: "));
        switch (opc){
            case 1:
                fin=kg*g;
                JOptionPane.showMessageDialog(null, kg+"kg = "+fin+"g");
                break;
            case 2:
                fin=kg*slug;
                JOptionPane.showMessageDialog(null, kg+"kg = "+fin+"slug");
                break;
            default:
                JOptionPane.showMessageDialog(null, "Opción Incorrecta...");
                break;
        }
    }
}