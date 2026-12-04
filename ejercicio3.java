package examen_ud3_ana;

/**
 * Se quiere analizar la temperatura de una plantación dividida en una
 * cuadrícula de 5 filas por 5 columnas. Para ello utilizarás dos matrices del
 * mismo tamaño: temperaturas y alertas . 1. Inicialización (1 punto): Rellena
 * la matriz temperaturas con valores aleatorios entre 15 y 40 (ambos
 * incluidos). Inicializa la matriz alertas rellenando todas sus casillas con
 * guiones ( - ). 2. Análisis de focos de calor (2,5 puntos): Recorre la matriz
 * temperaturas comprobando cada celda. Se considerará que una celda es un foco
 * de calor si su temperatura es estrictamente mayor que 30 y, además, es
 * superior a la de su vecino de arriba (justo en la fila superior). Cuando esto
 * ocurra, marca una A en esa misma posición de la matriz alertas . Nota: Ten
 * cuidado de no salirte de los límites de la matriz al comprobar el vecino
 * superior (las celdas de la primera fila no tienen vecino arriba, por lo que
 * nunca podrán ser foco de calor). 3. Resultados (1 punto): Muestra por
 * pantalla la matriz temperaturas , la matriz alertas y el número total de
 * alertas detectadas.
 *
 * @author ana zafra vallejo
 */
public class ejercicio3 {

    //PROCESO
    //Se cargan la matriz temperaturas con los valores aleatorios pedidos.
    public static void cargarTemperaturas(int[][] temperaturas) {
        int MAX = 40;
        int MIN = 15;

        for (int i = 0; i < temperaturas.length; i++) {
            for (int j = 0; j < temperaturas[i].length; j++) {
                temperaturas[i][j] = (int) (MIN + Math.random() * (MAX - MIN + 1));
            }
        }
    }

    //Se visualiza la matriz de temperaturas con los valores cargados anteriormente.
    public static void visualizarTemperaturas(int[][] temperaturas) {
        for (int i = 0; i < temperaturas.length; i++) {
            for (int j = 0; j < temperaturas[i].length; j++) {
                System.out.print(temperaturas[i][j] + " ");
            }
            System.out.println("");
        }

    }

    //Se cargan la matriz alertas con los guiones.
    public static void cargarAlertas(String[][] alertas) {
        for (int i = 0; i < alertas.length; i++) {
            for (int j = 0; j < alertas[i].length; j++) {
                alertas[i][j] = " - ";
            }
        }
    }

    //Se visualizan las alertas con lo cargado.
    public static void visualizarAlertas(String[][] alertas) {
        for (int i = 0; i < alertas.length; i++) {
            for (int j = 0; j < alertas[i].length; j++) {
                System.out.print(alertas[i][j] + " ");
            }
            System.out.println("");
        }

    }

    //Se ubican los focos de calor (numeros mayor que 30) y señalan en la matriz de alertas con A.
    public static void focoCalor(int[][] temperaturas, String[][] alertas) {

        int contadorAlertas = 0;

        for (int i = 0; i < alertas.length; i++) {
            for (int j = 0; j < alertas[i].length; j++) {

                if (i > 0 && temperaturas[i][j] > 30 && temperaturas[i][j] > temperaturas[i - 1][j]) {
                    alertas[i][j] = " A ";
                    contadorAlertas++;
                }

            }

        }

        visualizarAlertas(alertas); //Se visualiza la matriz de alertas.

        System.out.println("\nTotal de alertas detectadas: " + contadorAlertas);
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        //ENTRADA VARIABLES
        int[][] temperaturas = new int[5][5];
        String[][] alertas = new String[5][5];

        //PROGRAMA
        System.out.println("MATRIZ TEMPERATURAS");
        cargarTemperaturas(temperaturas); //Se cargan las temperaturas.
        visualizarTemperaturas(temperaturas); //Se visualiza la matriz de temperaturas.
        System.out.println("\nMATRIZ ALERTAS");
        cargarAlertas(alertas); //Se cargan las alertas.
        focoCalor(temperaturas, alertas); //Se contabiliza los focos de calor y se marcan.

        System.out.println("\nFin del programa.");
    }

}
