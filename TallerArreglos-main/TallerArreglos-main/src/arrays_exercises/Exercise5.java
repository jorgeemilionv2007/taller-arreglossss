package arrays_exercises;
import utils.Utility5;
import javax.swing.*;

public class Exercise5 {
    public static void execute() {
        main(new String[]{});
    }
    
    public static void main(String[] args) {
        final int SIZE = 10;
        
        // Read 10 numbers
        JOptionPane.showMessageDialog(null, "Vamos a ingresar " + SIZE + " números enteros");
        int[] numbers = Utility5.readIntegerArray(SIZE);
        
        try {
            // Find the maximum number
            int max = Utility5.findMax(numbers);
            
            // Count how many times the maximum number appears
            int count = Utility5.countOccurrences(numbers, max);
            
            // Display the result
            String message = "El número mayor es: " + max + "\n" +
                           "Se repite " + count + " vez/veces en el arreglo";
            
            JOptionPane.showMessageDialog(null, message);
            
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
    }
}
