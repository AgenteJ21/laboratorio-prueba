import java.util.Scanner;

public class ParOImpar {
    public static void main(String[] args) {
        // Crear objeto Scanner para leer entrada
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce un número entero: ");
        
        // Leer el número
        int numero = sc.nextInt();
        
        // Verificar si es par o impar
        if (numero % 2 == 0) {
            System.out.println("El número " + numero + " es PAR.");
        } else {
            System.out.println("El número " + numero + " es IMPAR.");
        }
        
        sc.close(); // Cerrar el scanner
    }
}

