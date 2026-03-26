import java.util.Scanner;

public class Programa {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese número 1: ");
        int a = sc.nextInt();

        System.out.print("Ingrese número 2: ");
        int b = sc.nextInt();

        System.out.print("Ingrese número factorial: ");
        int n = sc.nextInt();

        System.out.println("Multiplicación: " + (a*b));

        int suma=0;
        for(int i=1;i<=5;i++){
            suma+=i*i;
        }
        System.out.println("Suma cuadrados: "+suma);

        int fact=1;
        for(int i=1;i<=n;i++){
            fact*=i;
        }
        System.out.println("Factorial: "+fact);
    }
}