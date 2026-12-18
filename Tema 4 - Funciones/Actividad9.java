package Actividades;

import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class Actividad9 {
    //Primera función, recive los datos de las horas normales y calcula el salario mensual
    static double salario(double precioHora, int horas){
       //Creo la variable para el salario mensual y lo calculo
       double mensual = (precioHora * horas) * 30;
       //Devuelvo el resultado
       return mensual;
    }
    /*
        Segunda función sobrecargada, recive los datos de todas las horas y a cuanto se paga cada una
        y calcula el salario mensual total
    */
    static double salario(double precioHora, int horas, int horasExtra, double precioExtra){
        //Creo la variable para el salario mensual total con las horas extra incluidas y la calculo
        double mensualTotal = ((precioHora * horas) + (precioExtra * horasExtra)) * 30;
        //Devuelvo el resultado
        return mensualTotal;
    }
    public static void main(String[] args) {
        //Creo el objeto scanner para leer los datos 
        Scanner sc = new Scanner(System.in);
        
        //Pido los datos necesarios
        System.out.print("Introduce el salario por hora: ");
        double precioHora = sc.nextDouble();
        System.out.print("Introduce las horas trabajadas: ");
        int horas = sc.nextInt();
        System.out.print("Introduce las horas extraordinarias: ");
        int horasExtra = sc.nextInt();
        System.out.print("Introduce el precio de las horas extra: ");
        double precioExtra = sc.nextDouble();
        
        //Muestro por pantalla los resultados 
        System.out.println("El salario mensual es de: " + salario(precioHora, horas) + " euros");
        System.out.println("El salario mensual con horas extra es de: " + salario(precioHora, horas, horasExtra, precioExtra) + " euros");
    }
}