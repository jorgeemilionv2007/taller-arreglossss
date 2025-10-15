package arrays_exercises;
import utils.Utility9;
import javax.swing.*;

public class Exercise9 {
    public static void execute() {
        main(new String[]{});
    }
    
    public static void main(String[] args) {
        try {
            final int SIZE = 10;
            
            JOptionPane.showMessageDialog(null,
                "Bienvenido al generador de secuencias numéricas.\n" +
                "Por favor ingrese " + SIZE + " números enteros positivos.",
                "Bienvenida",
                JOptionPane.INFORMATION_MESSAGE);
            
            // Read 10 numbers
            int[] numbers = Utility9.readIntegerArray("Ingrese el número", SIZE);
            
            // Generate and display sequences
            String result = Utility9.generateNumberSequences(numbers);
            
            // Show results in a scrollable text area
            JTextArea textArea = new JTextArea(result, 15, 30);
            textArea.setEditable(false);
            JScrollPane scrollPane = new JScrollPane(textArea);
            
            JOptionPane.showMessageDialog(null, scrollPane, 
                "Secuencias generadas", 
                JOptionPane.INFORMATION_MESSAGE);
                
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,
                "Error inesperado: " + e.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE);
        } finally {
            JOptionPane.showMessageDialog(null,
                "¡Gracias por usar el generador de secuencias!",
                "Fin del programa",
                JOptionPane.INFORMATION_MESSAGE);
        }
    }
}
