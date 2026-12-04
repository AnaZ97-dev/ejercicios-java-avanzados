package examen_ud3_ana;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Desarrolla una aplicación en Java que, utilizando expresiones regulares,
 * detecte e imprima por pantalla únicamente los identificadores válidos dentro
 * de la siguiente cadena de texto, mostrando al final el total de
 * identificadores encontrados. String texto = "Fichajes hoy: EMP-204A,
 * emp-105B, EMP-88C, EMP-910D, EMP-450Z y EMP-712M."; Condiciones para que un
 * identificador sea válido: 1. Comienza exactamente por EMP- (en mayúsculas).
 * 2. Seguido de 3 dígitos numéricos. 3. Termina con una única letra mayúscula
 * comprendida entre la A y la M (ambas incluidas).
 *
 * @author ana zafra vallejo
 */
public class ejercicio2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        //ENTRADA VARIABLES
        String texto = "Fichajes hoy: EMP-204A, emp-105B, EMP-88C, EMP-910D, EMP-450Z y EMP-712M."; //Texto a buscar.
        Pattern patron = Pattern.compile("EMP-([0-9]){3}[A-M]"); //Patron que se va a bucar.
        Matcher acoplamiento = patron.matcher(texto); // Coincidencias.

        //PROGRAMA
        System.out.println("VALIDACION DE IDENTIFICADORES DE EMPLEADO");
        System.out.println("-----------------------------------------");

        boolean encontrado = false;
        int totalValidos = 0;

        do {

            encontrado = acoplamiento.find(); // Si encuentra un match.

            if (encontrado == true) {

                int inicio = acoplamiento.start(); //Donde empieza el match.
                int fin = acoplamiento.end(); //Donde acaba el match.

                totalValidos++; //Contador de encontrados.
                
                System.out.println("Identificador " + totalValidos + ": " + texto.substring(inicio,fin));
            }

        } while (encontrado == true);

        System.out.println("Total validos: " + totalValidos);

        System.out.println("\nFin del programa.");
    }

}
