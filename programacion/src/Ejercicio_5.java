import java.util.Scanner;

public class Ejercicio_5 {
    public static void main (String[]args){

        Scanner sc = new Scanner (System.in);

        System.out.print("Escribe tu edad = ");
        int edad =  sc.nextInt();


        if  (edad >= 18) {

            System.out.print("Eres mayor de edad puedes acceder");
        }
    }
}