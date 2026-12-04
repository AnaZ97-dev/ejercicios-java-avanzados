package examen_ud3_ana;

import java.util.Scanner;

/**
 * Escribe un programa en Java que pida al usuario 8 palabras por teclado y las
 * guarde en un array. Utilizando un array predefinido con los siguientes
 * animales: {"perro", "gato", "leon", "tigre", "oso", "lobo", "zorro"} : 1.
 * Carga y visualización (1 punto): Muestra el array original con las 8 palabras
 * introducidas por el usuario. 2. Recuento (1 punto): Indica por pantalla
 * cuántas de las palabras introducidas coinciden con algún animal de la lista
 * predefinida. 3. Reordenación (1,5 puntos): Genera y muestra un nuevo array de
 * 8 posiciones donde aparezcan primero los animales encontrados y a
 * continuación el resto de palabras introducidas.
 *
 * @author ana zafra vallejo
 */
public class ejercicio1 {

    //PROCESO
    //Introducion valores en el array Usuario.
    public static void cargarArrayUsuario(String[] arrayUsuario, Scanner sc) {
        for (int i = 0; i < arrayUsuario.length; i++) {
            System.out.print("Introduce el " + (1 + i) + " objeto de 8: ");
            arrayUsuario[i] = sc.nextLine();

        }
    }

    //Salida en pantalla del array usuario cargado.
    public static void visualizarArrayUsuario(String[] arrayUsuario) {
        System.out.println("\n--Array del usuario---");
        System.out.print("[");
        for (int i = 0; i < arrayUsuario.length; i++) {
            System.out.print(arrayUsuario[i] + ",");
        }
        System.out.print("]");
    }

    //Salida en pantalla del array ordenado.
    public static void visualizarArrayOrdenado(String[] arrayOrdenado) {
        System.out.println("\n--Array ordenado---");
        System.out.print("[");
        for (int i = 0; i < arrayOrdenado.length; i++) {
            System.out.print(arrayOrdenado[i] + ",");
        }
        System.out.print("]");
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        //ENTRADA VARIABLES
        Scanner sc = new Scanner(System.in);
        String[] arrayAnimales = {"perro", "gato", "leon", "tigre", "oso", "lobo", "zorro"};
        String[] arrayUsuario = new String[8];
        String[] arrayOrdenado = new String[8]; //Array nuevo para introducir los valores ordenados.

        //PROGRAMA
        System.out.println("CLASIFICACION DE ANIMALES");
        System.out.println("-------------------------");

        cargarArrayUsuario(arrayUsuario, sc); //Se carga el array usuario.
        visualizarArrayUsuario(arrayUsuario); //Se visualiza el array.

        //Contador de animales iguales en ambos arrays, tanto de usuario como de animales.
        int cantidad = 0;
        int puntero = 0;

        // Primero, los animales
        for (int i = 0; i < arrayUsuario.length; i++) {

            String palabraActual = arrayUsuario[i];

            for (int j = 0; j < arrayAnimales.length; j++) {

                if (palabraActual.equalsIgnoreCase(arrayAnimales[j])) {
                    cantidad++;
                    arrayOrdenado[puntero] = arrayAnimales[j];
                    puntero++;
                    break; // Si ya lo encontramos, no seguimos buscando.
                }
            }
        }

        // Después, el resto de palabras.
        for (int i = 0; i < arrayUsuario.length; i++) {

            String palabraActual = arrayUsuario[i];
            boolean esAnimal = false;

            for (int j = 0; j < arrayAnimales.length; j++) {

                if (palabraActual.equalsIgnoreCase(arrayAnimales[j])) {
                    esAnimal = true;
                    break;
                }
            }

            if (!esAnimal) {
                arrayOrdenado[puntero] = palabraActual;
                puntero++;
            }
        }

        System.out.println("");
        System.out.println("\nTotal de animales encontrados: " + cantidad);

        visualizarArrayOrdenado(arrayOrdenado);//Se visualiza el array ordenado.
        sc.close();

        System.out.println("");
        System.out.println("\nFin del programa.");

    }

}
