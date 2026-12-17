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
        String elementos[] = new String[lim];
        for (int i = 0; i < elementos.length; i++) {
            do{
                System.out.print("Ingrese el elemento " + (i+1) + ": ");
                elementos[i] = tcl.nextLine();
                inicial = Character.toUpperCase(elementos[i].charAt(0));
                if (inicial == 'A' || inicial == 'C' || inicial == 'T')
                    System.out.println("Marca no admitida, intente de nuevo");
            }while (inicial == 'A' || inicial == 'C' || inicial == 'T');
        }
        System.out.println("---Ingresos completados, las marcas ingresadas son:---");
        for (String elemento1 : elementos) {
            System.out.println("-" + elemento1);
        }
    }
}
/***
 * EVIDENCIA DEL RUN:
run:
Ingrese el limite del arreglo: 4
Ingrese el elemento 1: mazda
Ingrese el elemento 2: toyota
Marca no admitida, intente de nuevo
Ingrese el elemento 2: nesquik
Ingrese el elemento 3: alvaro diaz
Marca no admitida, intente de nuevo
Ingrese el elemento 3: kia
Ingrese el elemento 4: casa
Marca no admitida, intente de nuevo
Ingrese el elemento 4: hola
---Ingresos completados, las marcas ingresadas son:---
-mazda
-nesquik
-kia
-hola
BUILD SUCCESSFUL (total time: 29 seconds)
 */