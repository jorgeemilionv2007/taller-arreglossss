package utils;

import javax.swing.*;
import model.Student;

public class Utility10 {
    private static final String TITLE = "Sistema de Registro Estudiantil";
    
    public static Student[] readStudentData(int numStudents) {
        Student[] students = new Student[numStudents];
        for (int i = 0; i < numStudents; i++) {
            String id = getValidInput("Estudiante " + (i+1) + " de " + numStudents + 
                                   "\nIngrese la cédula:", "Cédula", false);
            byte gender = getGender(i+1);
            boolean works = getWorkStatus(i+1);
            double salary = works ? getSalary(i+1) : 0;
            students[i] = new Student(id, gender, salary, works);
        }
        return students;
    }
    
    private static byte getGender(int studentNum) {
        String[] options = {"Masculino", "Femenino"};
        int choice = JOptionPane.showOptionDialog(null, 
            "Estudiante " + studentNum + "\nSeleccione el género:", 
            TITLE, 
            JOptionPane.DEFAULT_OPTION, 
            JOptionPane.QUESTION_MESSAGE, 
            null, 
            options, 
            options[0]
        );
        return (byte)(choice + 1);
    }
    
    private static boolean getWorkStatus(int studentNum) {
        int choice = JOptionPane.showConfirmDialog(null, 
            "Estudiante " + studentNum + "\n¿El estudiante trabaja?", 
            TITLE, 
            JOptionPane.YES_NO_OPTION
        );
        return choice == JOptionPane.YES_OPTION;
    }
    
    private static double getSalary(int studentNum) {
        while (true) {
            try {
                String input = JOptionPane.showInputDialog(
                    null, 
                    "Estudiante " + studentNum + "\nIngrese el salario:", 
                    TITLE, 
                    JOptionPane.QUESTION_MESSAGE
                );
                
                if (input == null) {
                    if (confirmExit()) System.exit(0);
                    else continue;
                }
                
                input = input.trim().replace(',', '.');
                if (input.isEmpty()) {
                    showError("El campo no puede estar vacío");
                    continue;
                }
                
                double salary = Double.parseDouble(input);
                if (salary < 0) {
                    showError("El salario no puede ser negativo");
                    continue;
                }
                
                return salary;
                
            } catch (NumberFormatException e) {
                showError("Ingrese un valor numérico válido");
            }
        }
    }
    
    private static String getValidInput(String message, String field, boolean isNumeric) {
        while (true) {
            String input = JOptionPane.showInputDialog(null, message, TITLE, JOptionPane.QUESTION_MESSAGE);
            
            if (input == null) {
                if (confirmExit()) System.exit(0);
                else continue;
            }
            
            input = input.trim();
            if (input.isEmpty()) {
                showError(field + " no puede estar vacío");
                continue;
            }
            
            if (isNumeric && !input.matches("\\d+")) {
                showError("Ingrese un valor numérico válido");
                continue;
            }
            
            return input;
        }
    }
    
    private static boolean confirmExit() {
        return JOptionPane.showConfirmDialog(
            null, 
            "¿Está seguro que desea salir?", 
            "Confirmar salida", 
            JOptionPane.YES_NO_OPTION
        ) == JOptionPane.YES_OPTION;
    }
    
    private static void showError(String message) {
        JOptionPane.showMessageDialog(
            null, 
            "Error: " + message, 
            "Error de entrada", 
            JOptionPane.ERROR_MESSAGE
        );
    }
    
    public static String calculateAndShowStatistics(Student[] students) {
        if (students == null || students.length == 0) {
            return "No hay datos de estudiantes para mostrar.";
        }
        
        int totalStudents = 0, maleCount = 0, femaleCount = 0;
        int workingMales = 0, workingFemales = 0;
        double totalMaleSalary = 0, totalFemaleSalary = 0;
        
        // Contar estadísticas
        for (Student s : students) {
            if (s != null) {
                totalStudents++;
                if (s.getGender() == 1) {
                    maleCount++;
                    if (s.isWork()) {
                        workingMales++;
                        totalMaleSalary += s.getSalary();
                    }
                } else {
                    femaleCount++;
                    if (s.isWork()) {
                        workingFemales++;
                        totalFemaleSalary += s.getSalary();
                    }
                }
            }
        }
        
        if (totalStudents == 0) return "No hay datos válidos para mostrar.";
        
        // Calcular porcentajes
        double malePct = (maleCount * 100.0) / totalStudents;
        double femalePct = 100 - malePct;
        
        double workingMalePct = maleCount > 0 ? (workingMales * 100.0) / maleCount : 0;
        double workingFemalePct = femaleCount > 0 ? (workingFemales * 100.0) / femaleCount : 0;
        
        double avgMaleSalary = workingMales > 0 ? totalMaleSalary / workingMales : 0;
        double avgFemaleSalary = workingFemales > 0 ? totalFemaleSalary / workingFemales : 0;
        
        // Formatear resultados
        return String.format("""
            === ESTADÍSTICAS UNIVERSITARIAS ===
            
            DISTRIBUCIÓN POR GÉNERO
            ----------------------------------------
            Hombres: %d (%.1f%%)
            Mujeres: %d (%.1f%%)
            
            SITUACIÓN LABORAL
            ----------------------------------------
            Hombres que trabajan: %d/%d (%.1f%%)
            Mujeres que trabajan: %d/%d (%.1f%%)
            
            PROMEDIOS DE SUELDO
            ----------------------------------------
            Sueldo promedio hombres: $%,.2f
            Sueldo promedio mujeres: $%,.2f
            
            ========================================
            TOTAL ESTUDIANTES: %d
            """,
            maleCount, malePct, femaleCount, femalePct,
            workingMales, maleCount, workingMalePct,
            workingFemales, femaleCount, workingFemalePct,
            avgMaleSalary, avgFemaleSalary, totalStudents
        );
    }
}
