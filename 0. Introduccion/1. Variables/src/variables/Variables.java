package variables;

/**7
 *
 * @author Javier
 */
public class Variables {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
    //VALORES PRIMITIVOS
        // Estructura de declaracion de variable:
        // tipo nombre = valor (el valor no es necesario ponerlo siempre
        //numeros
        byte entero = 12; // -128 hasta 127
        short entero1 = 12456; // -32768 hasta 32767
        int entero2 = 12345678; // valores sin decimales
        long entero3 = 1234567894; //muchos numeros sin decimales
        //numero con decimales en muchos rangos de bits
        float decimal = 3.14f; //siempre que declares un floar agrega un 'f'
        double decimal1 = 3.14169246589; //se usa para numeros grandes enteros o decimales
            //gasta mucha ram
        char caracter = 'a'; //se usa para caracteres (letras o numeros)
        boolean decision = true; //true o false
    //VALORES NO PRIMITIVOS
        //los datos no primitivos no se ponen en variables de tipo primitivos
        Integer numero = null; //no se almacena nada
    //CADENAS
        String palabra = "Hola Gema";
    //CONSTANTES
        //a diferencia de la variable la constantes no cambia el valor
        // declarado y si se declara otro valor nos da un error
        final int constante = 10; //constante se agrega final
    
        System.out.println("Numero entero: " + entero);
        System.out.println("Numero entero1: "+entero1);
        System.out.println("Numero entero2: "+entero2);
        System.out.println("Numero entero3: "+entero3);
        System.out.println("Numero decimal: "+decimal);
        System.out.println("Numero decimal1: "+decimal1);
        System.out.println("Caracter: "+caracter);
        System.out.println("Decision: "+decision);
        System.out.println("El numero es: "+numero);
        System.out.println("La palabra es: "+palabra);
        //escribe sout y dale a tab (es un truco)
        System.out.println("La constante es: "+constante);
    }
    
}
