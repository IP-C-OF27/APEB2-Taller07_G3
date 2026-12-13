import java.util.Scanner;
/**
 * Ejercicio 03: "Genera una aplicación que permita ingresar valores a un 
 * arreglo de cadenas. El arreglo almacena el número de elementos que el usuario 
 * lo disponga. Se puede plantear el escenario que se ingresen nombres de marcas 
 * de vehículos.

Por ejemplo, si el usuario decide ingresar 5 marcas; el arreglo solo debe 
* permitir ingresar ese número de elementos.

Considerar las siguientes excepciones, no se contabilizan dentro del número de 
* elementos, marcas que empiecen con las letras A, C, T."
 * @author Gabriel Cueva, Joaquin Sanchez
 * @version 1.0
 */
public class Ejercicio03_MarcasEnArreglo {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int lim;
        char inicial;
        System.out.print("Ingrese el limite del arreglo: ");
        lim = tcl.nextInt();
        tcl.nextLine();
        String elemento[] = new String[lim];
        for (int i = 0; i < lim; i++) {
            do{
                System.out.print("Ingrese el elemento " + (i+1) + ": ");
                elemento[i] = tcl.nextLine();
                inicial = Character.toUpperCase(elemento[i].charAt(0));
            }while (inicial == 'A' || inicial == 'C' || inicial == 'T');
        }
    }
}
/***
 * EVIDENCIA DEL RUN:
run:
Ingrese el limite del arreglo: 4
Ingrese el elemento 1: Toyota
Ingrese el elemento 1: Chevrolet
Ingrese el elemento 1: Nissan
Ingrese el elemento 2: suzuki
Ingrese el elemento 3: nesquik
Ingrese el elemento 4: alvaro
Ingrese el elemento 4: bugatti
BUILD SUCCESSFUL (total time: 56 seconds)
 */