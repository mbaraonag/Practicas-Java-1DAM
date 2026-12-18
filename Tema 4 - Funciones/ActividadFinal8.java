package Actividades;

import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class ActividadFinal8 {
    //Función que muestra por consola cantidad números aleatorios entre un min y un max
    static void mostrarAleatorios(int cantidad, int min, int max){
        System.out.println("Números aleatorios generados:");

        for (int i = 0; i < cantidad; i++){
            //Genero un entero entre min y max
            int aleatorio = (int) (Math.random() * (max - min + 1)) + min;
            System.out.print(aleatorio + " ");
        }

        System.out.println(); // Salto de línea al terminar
    }

    public static void main(String[] args){
        //Creo el objeto scanner para leer los datos 
        Scanner sc = new Scanner(System.in);

        //Pido al usuario los datos
        System.out.print("¿Cuántos números aleatorios quieres generar?: ");
        int cantidad = sc.nextInt();
        System.out.print("Introduce el valor mínimo: ");
        int min = sc.nextInt();
        System.out.print("Introduce el valor máximo: ");
        int max = sc.nextInt();

        //Llamo a la función pasándole los 3 parámetros
        mostrarAleatorios(cantidad, min, max);
    }
}
