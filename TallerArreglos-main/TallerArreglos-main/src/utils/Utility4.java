package utils;
import javax.swing.*;

public class Utility4 {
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
    
    public static boolean endsWithFour(int number) {
        // Handle negative numbers by taking absolute value
        int absNumber = Math.abs(number);
        return absNumber % 10 == 4;
    }
    
    public static String findNumbersEndingWithFour(int[] array) {
        StringBuilder result = new StringBuilder();
        boolean found = false;
        
        for (int i = 0; i < array.length; i++) {
            if (endsWithFour(array[i])) {
                result.append("Número ").append(array[i]).append(" en posición ").append(i + 1).append("\n");
                found = true;
            }
        }
        
        if (!found) {
            return "No se encontraron números terminados en 4";
        }
        
        return result.toString();
    }
}
