package utils;
import javax.swing.*;

public class Utility6 {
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
    
    public static int calculateAverage(int[] array) {
        if (array == null || array.length == 0) {
            throw new IllegalArgumentException("El arreglo no puede estar vacío");
        }
        
        int sum = 0;
        for (int num : array) {
            sum += num;
        }
        return sum / array.length;
    }
    
    public static boolean contains(int[] array, int number) {
        for (int num : array) {
            if (num == number) {
                return true;
            }
        }
        return false;
    }
}
