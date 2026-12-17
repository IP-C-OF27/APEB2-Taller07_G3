/**
 * Ejercicio 07: "El primer ciclo paralelo C, cuenta con 24 estudiantes, de los 
 * cuales al finalizar el ciclo, la Dirección de la carrera de Computación a 
 * solicitado las siguientes estadísticas en función a los promedios obtenidos 
 * del ciclo por estudiantes (use 1 arreglo, no matrices, y para el promedio por 
 * estudiante, no ingrese el valor, si se debe autogenerar).

Promedio del ciclo, del paralelo C.
Listado de estudiantes con su nota por encima del promedio.
Listado de estudiantes con su nota por debajo del promedio.
Estudiante con la mejor calificación.
Estudiante con la calificación mas baja."
 * @author Gabriel Cueva, Joaquin Sanchez
 * @version 1.0 
 */
public class Ejercicio07_ParaleloC {
    public static void main(String[] args) {
        double promGeneral = 0;
        int lim = 24, arriba = 0, abajo = 0, mejor = 0, peor = 0, posEncima = 0, posDebajo = 0;
        double promedios[] = new double[lim];
        int encima[];
        int debajo[];
        for (int i = 0; i < lim; i++) {
            promedios[i] = Math.round(Math.random()*(10-0)*100)/100.0;
            promGeneral += promedios[i];
        }
        promGeneral /= lim;
        for (int i = 0; i < lim; i++) {
            if (promedios[i] > promGeneral)
                arriba++;
            else
                abajo++;
        }
        encima = new int [arriba];
        debajo = new int [abajo];
        for (int i = 0; i < lim; i++) {
            if (promedios[i] > promGeneral){
                encima[posEncima] = i;
                posEncima++;
            }
            else{
                debajo[posDebajo] = i;
                posDebajo++;
            }
        }
        for (int i = 1; i < lim; i++) {
            if (promedios[mejor] < promedios[i]){
                mejor = i;
            }
            if (promedios[peor] > promedios[i]){
                peor = i;
            }
        }
        System.out.printf("Promedio del paralelo: %.2f\n", promGeneral);
        System.out.print("Listado de estudiantes con nota mayor al promedio: ");
        for (int i = 0; i < arriba; i++) {
            System.out.printf("Est %d (%.2f)  ", (encima[i]+1), promedios[encima[i]]);
        }
        System.out.print("TOTAL ESTUDIANTES: " + arriba);
        System.out.printf("\nListado de estudiantes con nota menor al promedio: ");
        for (int i = 0; i < abajo; i++) {
            System.out.printf("Est %d (%.2f)  ", (debajo[i]+1), promedios[debajo[i]]);
        }
        System.out.println("TOTAL ESTUDIANTES: " + abajo);
        System.out.printf("Estudiante con la mejor calificacion: %d (nota obtenida: %.2f)\n", (mejor+1), promedios[mejor]);
        System.out.printf("Estudiante con la peor calificacion: %d (nota obtenida: %.2f)\n", (peor+1), promedios[peor]);
    }
}
/***
 * EVIDENCIA DEL RUN:
run:
Promedio del paralelo: 6,63
Listado de estudiantes con nota mayor al promedio: Est 1 (8,59)  Est 2 (7,59)  Est 3 (7,45)  Est 4 (7,03)  Est 5 (6,72)  Est 6 (8,21)  Est 7 (7,01)  Est 10 (9,33)  Est 12 (9,75)  Est 15 (9,29)  Est 16 (9,46)  Est 21 (9,61)  Est 22 (6,72)  TOTAL ESTUDIANTES: 13
Listado de estudiantes con nota menor al promedio: Est 8 (5,21)  Est 9 (5,59)  Est 11 (5,83)  Est 13 (4,20)  Est 14 (4,47)  Est 17 (5,80)  Est 18 (5,00)  Est 19 (2,40)  Est 20 (3,33)  Est 23 (4,07)  Est 24 (6,38)  TOTAL ESTUDIANTES: 11
Estudiante con la mejor calificacion: 12 (nota obtenida: 9,75)
Estudiante con la peor calificacion: 19 (nota obtenida: 2,40)
BUILD SUCCESSFUL (total time: 0 seconds)
 */