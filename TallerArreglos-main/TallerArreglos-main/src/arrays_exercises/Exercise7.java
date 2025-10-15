package arrays_exercises;
import utils.Utility7;
import javax.swing.*;

public class Exercise7 {
    public static void execute() {
        main(new String[]{});
    }
    
    public static void main(String[] args) {
        final int SIZE = 10;
        
        // Read 10 numbers
        JOptionPane.showMessageDialog(null, "Vamos a ingresar " + SIZE + " números enteros");
        int[] numbers = Utility7.readIntegerArray(SIZE);
        
        try {
            // Find the position of the number with the highest digit sum
            int position = Utility7.findPositionOfMaxDigitSum(numbers);
            int number = numbers[position];
            int digitSum = Utility7.sumOfDigits(number);
            
            // Display the result (adding 1 to position for 1-based index)
            String message = String.format(
                "El número con la mayor suma de dígitos es %d (suma: %d)\n" +
                "Se encuentra en la posición %d del arreglo.",
                number, digitSum, position + 1
            );
            
            JOptionPane.showMessageDialog(null, message);
            
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
    }
}
