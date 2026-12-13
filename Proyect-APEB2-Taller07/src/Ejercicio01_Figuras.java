import java.util.Scanner;
/**
 * Ejercicio 01: "Con el objetivo practicar el uso del ciclo repetitivo for, se 
 * propone que dado un límite, se presenten las siguientes figuras. Por ejemplo 
 * si el límite es 4:

Figura 1:
*
**
***
****
Figura 2:

     *
    ***
   *****
  *******
Figura 3:

     *
    ***
   *****
  *******
   *****
    ***
     *"
 * @author Gabriel Cueva, Joaquin Sanchez
 * @version 1.0
 */
public class Ejercicio01_Figuras {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int lim;
        System.out.print("Ingrese el limite: ");
        lim = tcl.nextInt();
        System.out.println("Figura 1:");
        for (int i = 1; i <= lim; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println("");
        }
        System.out.println("Figura 2:");
        for (int i = 1; i <= lim; i++) {
            for (int j = 1; j <= lim-i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= i*2-1; j++) {
                System.out.print("*");
            }
            System.out.println("");
        }
        System.out.println("Figura 3:");
        for (int i = 1; i <= lim; i++) {
            for (int j = 1; j <= lim-i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= i*2-1; j++) {
                System.out.print("*");
            }
            System.out.println("");
        }
        for (int i = 1; i <= lim - 1; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= (lim - i) * 2 - 1; j++) {
                System.out.print("*");
            }
            System.out.println("");
        }
    }
}
/***
 * EVIDENCIA DEL RUN:
run:
Ingrese el limite: 6
Figura 1:
*
**
***
****
*****
******
Figura 2:
     *
    ***
   *****
  *******
 *********
***********
Figura 3:
     *
    ***
   *****
  *******
 *********
***********
 *********
  *******
   *****
    ***
     *
BUILD SUCCESSFUL (total time: 13 seconds)
 */