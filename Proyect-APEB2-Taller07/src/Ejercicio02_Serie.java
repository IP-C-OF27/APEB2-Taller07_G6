
import java.util.Scanner;

/**
 * Escriba un programa que permita presentar la siguiente serie: 1/2, 1/3, 2/5,
 * 3/7, 5/11, 8/13, . . . fibonaccis / primos
 *
 * @Brithany Celi, Joel Valdez
 */
public class Ejercicio02_Serie {

    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int a = 1, b = 0, fib, cantP = 1, sec = 2, lim;
        boolean esPrimo = true;
        System.out.print("Ingresar lim: ");
        lim = tcl.nextInt();
        while (cantP <= lim) {
            for (int i = 2; i < sec; i++) {
                if (sec % i == 0) {
                    esPrimo = false;
                    break;
                }
            }
            if (esPrimo == true) {
                fib = a + b;
                a = b;
                b = fib;
                System.out.print(fib + "/" + sec + ", ");
                cantP++;
            }
            sec++;
            esPrimo = true;
        }
        System.out.println("fibonaccis / primos ");
    }
}
/**
 * Evidencia del run * run-single: Ingresar lim: 8 1/2, 1/3, 2/5, 3/7, 5/11,
 * 8/13, 13/17, 21/19, fibonaccis / primos BUILD SUCCESSFUL (total time: 21
 * seconds)
 */
