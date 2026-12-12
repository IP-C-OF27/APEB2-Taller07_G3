import java.util.Scanner;
/**
 * Ejercicio 04: "Dado el arreglo; determinar cuantos elementos están arriba de 
 * la media aritmética y cuantos están por debajo de la medía aritmética.

int[] arreglo = {1, 10, 11, 12, 12, 13, 16, 2, 3, 4, 9, 10, 21};"
 * @author Joaquin Sanchez, Gabriel Cueva
 * @version 1.0
 */
public class Ejercicio04_MediaAritmetica {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int arriba = 0, abajo = 0;
        int num[] = {1, 10, 11, 12, 12, 13, 16, 2, 3, 4, 9, 10, 21};
        double media = 0;
        for (int i = 0; i < 13; i++) {
            media += num[i];            
        }
        media = media / 13;
        System.out.printf("La media es: %.2f \n", media);
        for (int i = 0; i < 13; i++) {
            if (num[i] > media) {
                arriba++;
            }else
                abajo++;                
        }
        System.out.println("Hay "+arriba+" numeros mayores a la media!");
        System.out.println("Hay "+abajo+" numeros menores a la media!");
    }
}


/***
 * EVIDENCIA DEL RUN:
La media es: 9,54 
Hay 8 numeros mayores a la media!
Hay 5 numeros menores a la media!
BUILD SUCCESSFUL (total time: 0 seconds)
 */