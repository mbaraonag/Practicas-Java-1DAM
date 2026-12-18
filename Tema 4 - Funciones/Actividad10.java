package Actividades;

import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class Actividad10 {
    //Primera función, recive los datos, calcula y devuelve el precio total de los km recorridos
    static double costeViaje(double km, double precioKm){
        //Creo y calculo la variable del precio por distancia
        double viajeKm = km * precioKm;
        //Devuelvo el resultado
        return viajeKm;
    }
    //Segunda función, recive los datos, calcula y devuelve el precio total del viaje sin aparcamiento
    static double costeViaje(double km, double precioKm, double peaje){
        //Creo y calculo la variable para el coste del viaje con peajes
        double viajePeaje = (km * precioKm) + peaje;
        //Devuelvo el resultado
        return viajePeaje;
    }
    //Tercera función, recive los datos, calcula y devuelve el precio total del viaje
    static double costeViaje(double km, double precioKm, double peaje, double aparcamiento){
        //Creo y calculo la variable para el coste del viaje incluyendo todo
        double viajeTotal = (km * precioKm) + peaje + aparcamiento;
        //Devuelvo el resultado
        return viajeTotal;
    }
    public static void main(String[] args) {
        //Creo el objeto scanner para leer los datos 
        Scanner sc = new Scanner(System.in);
        
        //Pido los datos necesarios
        System.out.print("Introduce los km recorridos: ");
        double km = sc.nextDouble();
        System.out.print("Introduce el precio por km recorridos: ");
        double precioKm = sc.nextDouble();
        System.out.print("Introduce el importe fijo de peaje: ");
        double peaje = sc.nextDouble();
        System.out.print("Introduce el aparcamiento: ");
        double aparcamiento = sc.nextDouble();
        
        //Muestro por pantalla los resultados
        System.out.println("El coste del viaje por los km recorridos es de: " + costeViaje(km, precioKm) + " euros");
        System.out.println("El coste del viaje incluyendo km recorridos, los peajes es de: " + costeViaje(km, precioKm, peaje) + " euros");
        System.out.println("El coste del viaje incluyendo km recorridos, peajes y aparcamiento es de: " + costeViaje(km, precioKm, peaje, aparcamiento) + " euros");
    }
}