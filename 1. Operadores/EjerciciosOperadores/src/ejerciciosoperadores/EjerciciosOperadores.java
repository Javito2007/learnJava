package ejerciciosoperadores;
import java.util.Scanner;

public class EjerciciosOperadores {
    
    public static void main(String[] args) {
        /*Ejercicio 1: Hacer un programa que calcule e imprima
        la suma de tres calificaciones. 
        Scanner entrada = new Scanner(System.in);
        float nota1, nota2, nota3, suma;
        System.out.println("Digite las tres calificaciones: ");
        nota1=entrada.nextFloat();
        nota2=entrada.nextFloat();
        nota3=entrada.nextFloat();
        suma=nota1+nota2+nota3;
        System.out.println("\nLa suma es: "+suma);
        
        Ejercicio 2: Hacer un programa que calcule e imprima el salario
        semanal de un empleado a partir de sus horas semanales trabajadas
        y de su salario por hora.
        Scanner input=new Scanner(System.in);
        System.out.println("Ingresar horas de las 168 hr de la semana: ");
        float hora=input.nextFloat();
        System.out.println("Ingresar salario por hora: ");
        float salario=input.nextFloat();
        System.out.println("Salario semanal: "+(hora*salario));
        
        Ejercicio 3: Guillermo tiene N dolares. Luis tiene la mitad de lo
        que posee Guillermo. Juan tiene la mitad de lo que poseen Luis y
        Guillermo juntos. Hacer un programa que calcule e imprima la cantidad
        de dinero que tiene entre los tres
        Scanner entrada=new Scanner(System.in);
        float guillermo, luis, juan, juntos;
        System.out.print("Cantidad de dolares de Guillermo: ");
        guillermo=entrada.nextFloat();
        luis=guillermo/2;
        juan=(guillermo+luis)/2;
        juntos=guillermo+luis+juan;
        System.out.println("Guillermo: "+guillermo);
        System.out.println("Luis: "+luis);
        System.out.println("Juan: "+juan);
        System.out.println("Los tres: "+juntos);
        
        Ejercicio 4: Una compañía de venta de carros usados, paga a su
        personal de vetas un salario de $1000 mensuaes, mas una comisión
        $150 por cada carro vendido, más el 5% del valor de la venta por
        carro. Cada mes el capturista de la empresa ingresa en la computadora
        los datos pertinentes. Hacer un programa que calcule e imprima el
        salario mensual de un vendedor dado.
        Scanner input=new Scanner(System.in);
        float venta, tven, total;
        System.out.print("Ingresar valor de la venta: ");
        venta=input.nextFloat();
        tven=venta*0.05f;
        total=1000+150+tven;
        System.out.println("El salario total es: "+total);
        
        Ejercicio 5: La calificacion final de un estudiante de informatica
        se calcula con base a las calificaciones de cuatro aspectos de su
        rendimiento académico: participación, primer examen parcial, segundo
        examen parcial y examen final. Sabiendo que las calificaciones anteriores
        entran a la calificacion fianl con ponderaciones del 10%, 25%, 25% y 40%,
        Hacer un programa que calcule e imprima la calificaion final obtenida
        por un estudiante.
        Scanner entrada=new Scanner(System.in);
        float participacion, primerExamen, segundoExamen, examenFinal, notaFinal;
        System.out.print("Digite la nota de participacion: ");
        participacion=entrada.nextFloat();
        System.out.print("Digite la nota del primer exmane parcial: ");
        primerExamen=entrada.nextFloat();
        System.out.print("Digite la nota del segundo examen parcial: ");
        segundoExamen=entrada.nextFloat();
        System.out.print("Digite la nota del examen final: ");
        examenFinal=entrada.nextFloat();
        participacion*=0.10f;
        primerExamen*=0.25f;
        segundoExamen*=0.25f;
        examenFinal*=0.40f;
        notaFinal=participacion+primerExamen+segundoExamen+examenFinal;
        System.out.println("La nota final es: "+notaFinal);
        
        Ejercicio 6: Hacer un programa que calcule el cuadrado de una suma
        (a+b)^2 = a^2+b^2+2ab
        Scanner input=new Scanner(System.in);
        System.out.print("Ingresar el valor de a y b: ");
        float a=input.nextFloat();
        float b=input.nextFloat();
        System.out.println("El resultado es: "+((a+b)*(a+b)));
        
        Ejercicio 7: Construir un programa que, dado un número total de horas,
        devuelve el número de semanas, días y horas equivalentes. Por ejemplo,
        dado un total de 1000 horas debe mostrar 5 semanas, 6 días y 16 horas.
        Scanner entrada=new Scanner(System.in);
        int horasTotales, semas, dias, horas;
        System.out.print("Digite el numero de horas: ");
        horasTotales=entrada.nextInt();
        semas=horasTotales/168;
        dias=horasTotales%168/24;
        horas=horasTotales%24;
        System.out.println("\nEl equivalente es: ");
        System.out.println("semanas: "+semas);
        System.out.println("días: "+dias);
        System.out.println("horas: "+horas);
        
        Ejercicio 8: Construir un programa que calcule y muestre por pantalla
        las raíces de la ecuacion de segundo grado de coeficientes reales.
        ax^2+bx+c=0;    x=(-b+-sqrt(b^2-4ac))/2a
        Scanner input=new Scanner(System.in);
        int a, b, c;
        float x1, x2, raiz, resul1, resul2;
        System.out.println("Ingresar valor de a: ");
        a=input.nextInt();
        System.out.println("Ingresar valor de b: ");
        b=input.nextInt();
        System.out.println("Ingresar valor de c: ");
        c=input.nextInt();
        raiz=(float)Math.sqrt((Math.pow(b, 2))-((4*a)*c));
        x1=(-b+raiz)/2*a;
        x2=(-b-raiz)/2*a;
        resul1=(float)((a*(x1*x1))+(b*x1)+c);
        resul2=(float)((a*(x2*x2))+(b*x2)+c);
        System.out.println("x1: "+x1);
        System.out.println("x2: "+x2);
        System.out.println("El resultado de ax^2+bx+c=0: "+resul1);
        System.out.println("El resultado 2: "+resul2);
        //para comprobrar, resolver x^2-5x+6=0;
        //x1=3, x2=2;*/
    }
}
