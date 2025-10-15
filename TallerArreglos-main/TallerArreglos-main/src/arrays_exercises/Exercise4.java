package arrays_exercises;
import utils.Utility4;
import javax.swing.*;

public class Exercise4 {
    public static void execute() {
        main(new String[]{});
    }
    
    public static void main(String[] args) {
        final int SIZE = 10;
        
        // Read 10 numbers
        JOptionPane.showMessageDialog(null, "Vamos a ingresar " + SIZE + " números enteros");
        int[] numbers = Utility4.readIntegerArray(SIZE);
        
        // Find numbers ending with 4
        String result = Utility4.findNumbersEndingWithFour(numbers);
        
        // Display the result
        JOptionPane.showMessageDialog(null, 
            "Números terminados en 4:\n\n" + result);
    }
}
