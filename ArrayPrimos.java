import java.util.Scanner;

public class ArrayPrimos {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Ingrese el tamaño del array: ");
        int n = teclado.nextInt();

        int[] primos = new int[n];
        int contador = 0;

        while (contador < n) {
            System.out.print("Ingrese un número: ");
            int num = teclado.nextInt();

            if (esPrimo(num)) {
                primos[contador] = num;
                contador++;
            } else {
                System.out.println("No es primo, no se guarda.");
            }
        }

        System.out.println("Números primos guardados:");
        for (int i = 0; i < primos.length; i++) {
            System.out.println(primos[i]);
        }

        teclado.close();
    }

    public static boolean esPrimo(int num) {
        if (num <= 1) return false;

        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0) {
                return false;
            }
        }
        return true;
    }
}