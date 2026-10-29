import java.util.Scanner;

public class Ejercicio_5 {
    public static void main (String[]args){

        Scanner sc = new Scanner (System.in);

        System.out.print("Escribe el numero de millas que desea transferir = ");
        double millas =  sc.nextDouble();


        System.out.println(millas + " millas son " + millas * 1852.00 + " metros");
    }
}