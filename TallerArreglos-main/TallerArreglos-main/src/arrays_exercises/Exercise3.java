package arrays_exercises;
import utils.Utility3;
import javax.swing.*;

public class Exercise3 {
    public static void execute() {
        main(new String[]{});
    }
    
    public static void main(String[] args) {
        final int PRIME_COUNT = 10;
        final int MIN_RANGE = 100;
        final int MAX_RANGE = 300;
        
        // Find 10 prime numbers between 100 and 300
        int[] primes = Utility3.findPrimesInRange(MIN_RANGE, MAX_RANGE, PRIME_COUNT);
        
        // Display the results
        String message = "Los primeros " + PRIME_COUNT + " números primos entre " + 
                        MIN_RANGE + " y " + MAX_RANGE + " son:\n\n" +
                        Utility3.arrayToString(primes);
        
        JOptionPane.showMessageDialog(null, message);
    }
}
