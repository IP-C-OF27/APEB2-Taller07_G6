
import java.util.Arrays;
import java.util.Scanner;

public class NewClass {

    public static void main(String[] args) {
        int tamanio = 0;
        String marca;
        Scanner tcl = new Scanner(System.in);
        System.out.println("Dame tamanio : ");
        tamanio = tcl.nextInt();
        String marcas[] = new String[tamanio];
        for (int i = 0; i < marcas.length; i++) {
            while (true) {
                System.out.println("Dame marca: ");
                marca = tcl.next();
                char ini = marca.charAt(0);
                if (ini != 'A' && ini != 'C' && ini != 'T') {
                    break;
                } else {
                    System.out.println("Error marca");
                }
            }
            marcas[i] = marca;
        }
        System.out.println("INGRESOS EXITOSOS LAS MARC INGR SON: \n " + Arrays.toString(marcas));
        
        }
    }
