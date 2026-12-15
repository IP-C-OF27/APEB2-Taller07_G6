import java.util.Scanner;
/**
 * Ejercicio 02: "Escriba un programa que permita presentar la siguiente serie:
 * 1/2, 1/3, 2/5, 3/7, 5/11, 8/13, . . . fibonaccis / primos "
 * @author Brithany Celi, Joel Valdez
 * @version 1.0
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
/***
 * EVIDENCIA DEL RUN:
 * Ingresar lim: 10
 * 1/2, 1/3, 2/5, 3/7, 5/11, 8/13, 13/17, 21/19, 34/23, 55/29, fibonaccis / primos 
 * BUILD SUCCESSFUL (total time: 4 seconds)
 */