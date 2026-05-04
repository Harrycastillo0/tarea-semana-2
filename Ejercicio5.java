 
import java.util.Scanner;

public class Ejercicio5 {
    public static void main(String[] args) {
        
        Scanner teclado = new Scanner(System.in);
        
        System.out.println("Escribe un numero de 5 digitos: ");
        int numero = teclado.nextInt();
        
        // sacar cada digito uno por uno
        int digito1 = numero / 10000;
        int digito2 = (numero / 1000) % 10;
        int digito3 = (numero / 100) % 10;
        int digito4 = (numero / 10) % 10;
        int digito5 = numero % 10;
        
        System.out.println(digito1 + "   " + digito2 + "   " + digito3 + "   " + digito4 + "   " + digito5);
        
    }
}