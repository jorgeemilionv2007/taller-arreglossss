package arrays_exercises;
import utils.Utility6;
import javax.swing.*;

public class Exercise6 {
    public static void execute() {
        main(new String[]{});
    }
    
    public static void main(String[] args) {
        final int SIZE = 10;
        
        // Read 10 numbers
        JOptionPane.showMessageDialog(null, "Vamos a ingresar " + SIZE + " números enteros");
        int[] numbers = Utility6.readIntegerArray(SIZE);
        
        try {
            // Calculate the integer average
            int average = Utility6.calculateAverage(numbers);
            
            // Check if the average exists in the array
            boolean containsAverage = Utility6.contains(numbers, average);
            
            // Prepare the result message
            String message = "El promedio entero es: " + average + "\n";
            if (containsAverage) {
                message += "El promedio SÍ se encuentra en el arreglo.";
            } else {
                message += "El promedio NO se encuentra en el arreglo.";
            }
            
            JOptionPane.showMessageDialog(null, message);
            
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
    }
}
