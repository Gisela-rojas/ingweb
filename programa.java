public class Programa {
    public static void main(String[] args) {
        int a=5,b=3;
        System.out.println("Multiplicación: "+(a*b));

        int suma=0;
        for(int i=1;i<=5;i++){
            suma+=i*i;
        }
        System.out.println("Suma cuadrados: "+suma);

        int n=5,fact=1;
        for(int i=1;i<=n;i++){
            fact*=i;
        }
        System.out.println("Factorial: "+fact);
    }
}