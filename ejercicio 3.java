ejercicio 3
import java.util.Scanner;

public class Ejercicio3 {
    public static void main(String[] args) {
        
        Scanner teclado = new Scanner(System.in);
        
        System.out.println("Escribe el primer numero: ");
        int numero1 = teclado.nextInt();
        
        System.out.println("Escribe el segundo numero: ");
        int numero2 = teclado.nextInt();
        
        System.out.println("Escribe el tercer numero: ");
        int numero3 = teclado.nextInt();
        
        int suma = numero1 + numero2 + numero3;
        double promedio = suma / 3.0;
        int producto = numero1 * numero2 * numero3;
        
        // buscar el menor
        int menor = numero1;
        if (numero2 < menor) {
            menor = numero2;
        }
        if (numero3 < menor) {
            menor = numero3;
        }
        
        // buscar el mayor
        int mayor = numero1;
        if (numero2 > mayor) {
            mayor = numero2;
        }
        if (numero3 > mayor) {
            mayor = numero3;
        }
        
        System.out.println("La suma es: " + suma);
        System.out.println("El promedio es: " + promedio);
        System.out.println("El producto es: " + producto);
        System.out.println("El numero menor es: " + menor);
        System.out.println("El numero mayor es: " + mayor);
        
    }
}