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
        int a = 0, b = 1, fib, cantP = 1, sec = 2, lim = 10;
        boolean esPrimo = true;
        System.out.print("Ingrese el limite: ");
        lim = tcl.nextInt();
        fib = a + b;
        while (cantP <= lim){
            for (int i = 2; i < sec; i++) {
                if (sec % i == 0) {
                    esPrimo = false;
                    break;
                }
            }
            if (esPrimo == true){
                fib = a + b;
            a = b;
            b = fib;
                System.out.print(fib + "/"+ sec + ", ");
                cantP++;
            }
                sec++;
                esPrimo = true;
        }
        System.out.println("");
    }
}


/***
 * EVIDENCIA DEL RUN:
 * Pegue aquí la evidencia de la ejecución del .java
 */