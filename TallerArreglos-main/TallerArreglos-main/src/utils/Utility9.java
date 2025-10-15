package utils;

import javax.swing.*;

public class Utility9 {
    public static int readInteger(String message) {
        String input;
        while (true) {
            try {
                input = JOptionPane.showInputDialog(null, message, "Entrada de Números", JOptionPane.QUESTION_MESSAGE);
                if (input == null) {
                    System.exit(0);
                }
                int number = Integer.parseInt(input);
                if (number < 1) {
                    throw new NumberFormatException("El número debe ser mayor que 0");
                }
                return number;
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, 
                    "Error: " + e.getMessage() + "\n" +
                    "Por favor ingrese un número entero positivo.",
                    "Error de entrada",
                    JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    public static int[] readIntegerArray(String message, int size) {
        int[] numbers = new int[size];
        for (int i = 0; i < size; i++) {
            numbers[i] = readInteger(message + " " + (i + 1) + ":");
        }
        return numbers;
    }
    
    public static String generateNumberSequences(int[] numbers) {
        StringBuilder result = new StringBuilder("Secuencias generadas:\n\n");
        
        for (int i = 0; i < numbers.length; i++) {
            result.append("Número ").append(i + 1).append(" (").append(numbers[i]).append("):\t");
            
            // Generate sequence from 1 to the current number
            for (int j = 1; j <= numbers[i]; j++) {
                result.append(j);
                if (j < numbers[i]) {
                    result.append(", ");
                }
            }
            
            // Add spacing between sequences
            result.append("\n\n");
        }
        
        return result.toString();
    }
}
