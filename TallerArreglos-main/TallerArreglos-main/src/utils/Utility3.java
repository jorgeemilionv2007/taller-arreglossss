package utils;
import javax.swing.*;

public class Utility3 {
    private static boolean isPrime(int number) {
        if (number <= 1) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(number); i++) {
            if (number % i == 0) {
                return false;
            }
        }
        return true;
    }
    
    public static int[] findPrimesInRange(int start, int end, int count) {
        int[] primes = new int[count];
        int found = 0;
        int current = start;
        
        while (found < count && current <= end) {
            if (isPrime(current)) {
                primes[found] = current;
                found++;
            }
            current++;
        }
        
        // If we didn't find enough primes, return a smaller array
        if (found < count) {
            int[] result = new int[found];
            System.arraycopy(primes, 0, result, 0, found);
            return result;
        }
        
        return primes;
    }
    
    public static String arrayToString(int[] array) {
        if (array == null || array.length == 0) {
            return "No se encontraron números primos en el rango especificado.";
        }
        
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < array.length; i++) {
            sb.append("Número primo ").append(i + 1).append(": ").append(array[i]).append("\n");
        }
        return sb.toString();
    }
}
