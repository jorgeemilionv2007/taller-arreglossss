package utils;

import javax.swing.*;

public class Utility {
    public static int readInteger(String message){
        int number;
        while (true) {
            try {
                number = Integer.parseInt(JOptionPane.showInputDialog(message));
                if (number < 0) {
                    JOptionPane.showMessageDialog(null, "Por favor ingrese un número positivo");
                    continue;
                }
                return number;
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "No sea bruto le pedí un número");
            }
        }


        //return numero;
    }

    public static int[] readIntegerArray(String message, int size){
        int[] array = new int[size];
        for(int i = 0; i < size; i++){
            array[i] = readInteger(message + (i+1));
        }
        return array;
    }

    public static long calculateFactorial(int n){
        long factorial = 1;
        for (int i = 1; i <= n; i++){
            factorial *= i;
        }
        return factorial;
    }

    public static String showArrayInteger(int[] array){
        String  result = "";
        for(int i = 0; i < array.length; i++){
            result += array[i] + " \n";
        }
        return result;
    }

    public static String showArrayLongs(long[] array){
        String  result = "";
        for(int i = 0; i < array.length; i++){
            result += array[i] + " \n";
        }
        return result;
    }

}
