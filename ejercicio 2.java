ejercicio 2
import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args) {
        
        Scanner teclado = new Scanner(System.in);
        
        System.out.println("Escribe el primer numero entero: ");
        int numero1 = teclado.nextInt();
        
        System.out.println("Escribe el segundo numero entero: ");
        int numero2 = teclado.nextInt();
        
        if (numero1 > numero2) {
            System.out.println(numero1 + " es mas grande");
        }
        
        if (numero2 > numero1) {
            System.out.println(numero2 + " es mas grande");
        }
        
        if (numero1 == numero2) {
            System.out.println("Estos numeros son iguales");
        }
        
    }
}