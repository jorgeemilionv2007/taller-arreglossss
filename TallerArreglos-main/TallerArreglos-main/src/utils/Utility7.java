package utils;
import javax.swing.*;

public class Utility7 {
    public static int readInteger(String message) {
        int number;
        while (true) {
            try {
                number = Integer.parseInt(JOptionPane.showInputDialog(message));
                return number;
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Por favor ingrese un número entero válido");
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
    
    public static int sumOfDigits(int number) {
        // Handle negative numbers by taking absolute value
        number = Math.abs(number);
        int sum = 0;
        
        while (number > 0) {
            sum += number % 10;  // Add the last digit
            number /= 10;        // Remove the last digit
        }
        
        return sum;
    }
    
    public static int findPositionOfMaxDigitSum(int[] array) {
        if (array == null || array.length == 0) {
            throw new IllegalArgumentException("El arreglo no puede estar vacío");
        }
        
        int maxSum = -1;
        int maxPosition = 0;
        
        for (int i = 0; i < array.length; i++) {
            int currentSum = sumOfDigits(array[i]);
            if (currentSum > maxSum) {
                maxSum = currentSum;
                maxPosition = i;
            }
        }
        
        return maxPosition;
    }
}
