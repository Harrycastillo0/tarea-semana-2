import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {
        
        Scanner teclado = new Scanner(System.in);
        
        System.out.println("Escribe el primer numero: ");
        double numero1 = teclado.nextDouble();
        
        System.out.println("Escribe el segundo numero: ");
        double numero2 = teclado.nextDouble();
        
        double suma = numero1 + numero2;
        double resta = numero1 - numero2;
        double multiplicacion = numero1 * numero2;
        double division = numero1 / numero2;
        
        System.out.println("La suma es: " + suma);
        System.out.println("El producto es: " + multiplicacion);
        System.out.println("La diferencia es: " + resta);
        System.out.println("El cociente es: " + division);
        
    }
}