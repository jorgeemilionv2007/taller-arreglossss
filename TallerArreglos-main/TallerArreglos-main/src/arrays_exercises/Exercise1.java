package arrays_exercises;

import utils.Utility1;
import javax.swing.*;

public class Exercise1 {
    public static void execute() {
        main(new String[]{});
    }
    
    public static void main(String[] args) {
        final int SIZE = 10;
        
        // Read 10 numbers
        int[] numbers = Utility1.readIntegerArray(SIZE);
        
        // Find the position of the maximum number
        int maxPosition = Utility1.findMaxPosition(numbers);
        
        // Display the result
        if (maxPosition != -1) {
            JOptionPane.showMessageDialog(null, 
                "El mayor número es " + numbers[maxPosition] + 
                " y se encuentra en la posición " + (maxPosition + 1));
        } else {
            JOptionPane.showMessageDialog(null, "No se ingresaron números");
        }
    }
}
