/**
 * Ejercicio04
Dado el arreglo; determinar cuantos elementos están arriba de la media aritmética y cuantos están por debajo de la medía aritmética
int[] arreglo = {1, 10, 11, 12, 12, 13, 16, 2, 3, 4, 9, 10, 21};
 * @author Brithany Celi, Joel Valdez
 * @version 1.0
 */
public class Ejercicio04_Arreglo {

    public static void main(String[] args) {
        int[] arreglo = {1, 10, 11, 12, 12, 13, 16, 2, 3, 4, 9, 10, 21};
        int sumatoria = 0, conteosup = 0, conteoinf = 0;
        double media = 0;
        for (int i : arreglo) {
            sumatoria += i;
        }
        media = sumatoria / arreglo.length;
        for (int i = 0; i < arreglo.length; i++) {
            if (arreglo[i] > media) {
                conteosup++;
            } else {
                conteoinf++;
            }
        }
        System.out.println("Por arriba de " + media + "hay: " + conteosup);
        System.out.println("Por arriba de " + media + "hay: " + conteoinf);
    }
}
/***
 * EVIDENCIA DEL RUN:
 Por arriba de 9.0 hay: 8
Por arriba de 9.0 hay: 5
BUILD SUCCESSFUL (total time: 0 seconds)
 */