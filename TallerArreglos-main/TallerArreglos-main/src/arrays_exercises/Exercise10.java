package arrays_exercises;

import utils.Utility10;
import javax.swing.*;

public class Exercise10 {
    private static final int NUM_STUDENTS = 50;

    public static void execute() {
        try {
            // Show welcome message with instructions
            JOptionPane.showMessageDialog(null,
                "ENCUESTA UNIVERSITARIA\n" +
                "Se le solicitarán los siguientes datos para cada estudiante:\n" +
                "1. Cédula\n" +
                "2. Sexo (1-Masculino, 2-Femenino)\n" +
                "3. Situación laboral (1-Trabaja, 2-No trabaja)\n" +
                "4. Sueldo (solo si trabaja, valor entero)\n\n" +
                "Total de estudiantes a registrar: " + NUM_STUDENTS,
                "Bienvenido al Sistema de Encuestas",
                JOptionPane.INFORMATION_MESSAGE);
            
            // Get student data
            var students = Utility10.readStudentData(NUM_STUDENTS);
            
            // Calculate and show statistics
            String statistics = Utility10.calculateAndShowStatistics(students);
            
            // Display results in a scrollable text area
            JTextArea textArea = new JTextArea(statistics, 20, 50);
            textArea.setEditable(false);
            JScrollPane scrollPane = new JScrollPane(textArea);
            
            JOptionPane.showMessageDialog(null, scrollPane,
                "Resultados de la Encuesta",
                JOptionPane.INFORMATION_MESSAGE);
                
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,
                "Error inesperado: " + e.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE);
        }
    }
}
