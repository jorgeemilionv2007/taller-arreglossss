package utils;

import javax.swing.*;

public class Utility8 {
    public static int readInteger(String message) {
        int number;
        while (true) {
            try {
                String input = JOptionPane.showInputDialog(message);
                if (input == null) {
                    System.exit(0);
                }
                number = Integer.parseInt(input);
                if (number < 0) {
                    JOptionPane.showMessageDialog(null, "Por favor ingrese un número positivo");
                    continue;
                }
                return number;
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Error: Debe ingresar un número entero válido");
            }
        }
    }

    public static int[] readIntegerArray(String message, int size) {
        int[] array = new int[size];
        for (int i = 0; i < size; i++) {
            array[i] = readInteger(message + " " + (i + 1) + ":");
        }
        return array;
    }

    public static long calculateFactorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("No se puede calcular el factorial de un número negativo");
        }
        long factorial = 1;
        for (int i = 2; i <= n; i++) {
            factorial *= i;
        }
        return factorial;
    }

    public static String showArrayLongs(long[] array) {
        if (array == null || array.length == 0) {
            return "El arreglo está vacío";
        }
        
        StringBuilder result = new StringBuilder("Factoriales calculados:\n");
        for (int i = 0; i < array.length; i++) {
            result.append("Número ").append(i + 1).append(": ").append(array[i]).append("\n");
        }
        return result.toString();
    }
}
