import java.util.Scanner;

public class ejercicio4 {
    public static void main(String[]args) {
        Double price1, price2, discount;
        Scanner sc = new Scanner(System.in);

        System.out.print("Escribeme el precio del articulo = ");
        price1 = sc.nextDouble();

        System.out.print("Escribeme el precio de venta real = ");
        price2 = sc.nextDouble();

        discount = price2 / price1;
        discount = 1 - discount;
        discount = discount * 100;
        System.out.println(discount);
    }
}
