package utils;
import javax.swing.*;

public class Utility2 {
    public static int readInteger(String message) {
        int number;
        while (true) {
            try {
                number = Integer.parseInt(JOptionPane.showInputDialog(message));
                return number;
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Por favor ingrese un número válido");
            }
        }
    }
    
    public static int[] readIntegerArray(int size) {
        int[] array = new int[size];
        for (int i = 0; i < size; i++) {
            array[i] = readInteger("Ingrese el número " + (i + 1) + ":");
        }
        return array;
    }
    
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
    
    public static int findLargestPrimePosition(int[] array) {
        int maxPrimeIndex = -1;
        int maxPrime = Integer.MIN_VALUE;
        
        for (int i = 0; i < array.length; i++) {
            if (isPrime(array[i]) && array[i] > maxPrime) {
                maxPrime = array[i];
                maxPrimeIndex = i;
            }
        }
        
        return maxPrimeIndex;
    }
}
