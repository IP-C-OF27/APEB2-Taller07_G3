import java.util.Scanner;
/**
 * Ejercicio 02: "Escriba un programa que permita presentar la siguiente serie:
1/2, 1/3, 2/5, 3/7, 5/11, 8/13, . . . fibonaccis / primos "
 * @author Joaquin Sanchez, Gabriel Cueva
 * @version 1.0
 */
public class Ejercicio02_SerieFiboPrimo {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int a = 1, b = 1, aux, cantP = 1, sec = 2, lim;
        boolean esPrimo;
        System.out.print("Ingrese el limite: ");
        lim = tcl.nextInt();
        while (cantP <= lim) {
            esPrimo = true;
            for (int i = 2; i < sec; i++) {
                if (sec % i == 0) {
                    esPrimo = false;
                    break;
                }
            }
            if (esPrimo) {
                System.out.print(a + "/" + sec + ", ");
                aux = a + b;
                a = b;
                b = aux;
                cantP++;
            }
            sec++;
        }
        System.out.println();
    }
}
/***
 * EVIDENCIA DEL RUN:
run:
Ingrese el limite: 8
1/2, 1/3, 2/5, 3/7, 5/11, 8/13, 13/17, 21/19, 
BUILD SUCCESSFUL (total time: 1 second)
*/