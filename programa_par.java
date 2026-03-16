import java.util.Scanner;

public class programa_par {
    public static void main(String[] args) {
        Scanner sc = new java.util.Scanner(System.in);
        int numero = sc.nextInt(); 

        if (numero % 2 == 0) {
            System.out.println(numero + " es un número par.");
        } else {
            System.out.println(numero + " es un número impar.");
        }
    }
}