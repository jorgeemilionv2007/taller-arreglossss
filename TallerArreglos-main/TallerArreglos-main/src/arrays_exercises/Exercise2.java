package arrays_exercises;
import utils.Utility2;
import javax.swing.*;

public class Exercise2 {
    public static void execute() {
        main(new String[]{});
    }
    
    public static void main(String[] args) {
        final int SIZE = 10;
        
        // Read 10 numbers
        int[] numbers = Utility2.readIntegerArray(SIZE);
        
        // Find the position of the largest prime number
        int primePosition = Utility2.findLargestPrimePosition(numbers);
        
        // Display the result
        if (primePosition != -1) {
            JOptionPane.showMessageDialog(null, 
                "El mayor número primo es " + numbers[primePosition] + 
                " y se encuentra en la posición " + (primePosition + 1));
        } else {
            JOptionPane.showMessageDialog(null, "No se encontraron números primos en el arreglo");
        }
    }
}
