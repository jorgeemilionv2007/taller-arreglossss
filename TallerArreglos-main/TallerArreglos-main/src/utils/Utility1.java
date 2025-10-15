package utils;
import javax.swing.*;

public class Utility1 {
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
    
    public static int findMaxPosition(int[] array) {
        if (array == null || array.length == 0) {
            return -1;
        }
        
        int maxIndex = 0;
        for (int i = 1; i < array.length; i++) {
            if (array[i] > array[maxIndex]) {
                maxIndex = i;
            }
        }
        return maxIndex;
    }
}
