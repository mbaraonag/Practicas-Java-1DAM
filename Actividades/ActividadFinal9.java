package Actividades;

import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class ActividadFinal9{
    //Función de la Actividad 4.8
    static void mostrarAleatorios(int cantidad, int min, int max){
        //Muestro por pantalla un mensaje para indicar los números generados
        System.out.println("Números aleatorios enteros generados:");
        
        //Planteo un bucle para que recorra hasta la cantidad
        for (int i = 0; i < cantidad; i++){
            //Genero el número aleatorio
            int aleatorio = (int) (Math.random() * (max - min + 1)) + min;
            //Lo muesto por pantalla
            System.out.print(aleatorio + " ");
        }

        System.out.println();
    }
    //Función sobrecargada
    static void mostrarAleatorios(int cantidad){
        //Muestro por pantalla el resultado
        System.out.println("Números aleatorios reales (entre 0 y 1) generados:");
        //Planteo un bucle for para recorrer hasta la cantidad 
        for (int i = 0; i < cantidad; i++){
            //Math.random() ya devuelve directamente un double entre 0.0 y 1.0
            System.out.print(Math.random() + " ");
        }
        System.out.println();
    }

    public static void main(String[] args){
        //Creo el objeto scanner para leer los datos 
        Scanner sc = new Scanner(System.in);
        
        //Pido al usuario los datos necesarios
        System.out.print("¿Cuántos números aleatorios quieres generar?: ");
        int cantidad = sc.nextInt();
        System.out.print("Introduce el valor mínimo (para los enteros): ");
        int min = sc.nextInt();
        System.out.print("Introduce el valor máximo (para los enteros): ");
        int max = sc.nextInt();

        //Llamo a la función con 3 parámetros (enteros entre min y max)
        mostrarAleatorios(cantidad, min, max);

        //Llamo a la función sobrecargada con 1 parámetro (reales entre 0 y 1)
        mostrarAleatorios(cantidad);
    }
}
