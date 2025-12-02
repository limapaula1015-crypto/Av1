package com.mycompany.PaulaQUES2;

import javax.swing.JOptionPane;

public class PaulaQUES2 {
    public static void main(String[] args) {
        // Entrada da temperatura em Celsius
        double celsius = Double.parseDouble(JOptionPane.showInputDialog("Digite a temperatura em Celsius"));

        // Cálculo da temperatura em Fahrenheit
        double fahrenheit = (celsius * 9 / 5) + 32;

        // Cálculo da temperatura em Kelvin
        double kelvin = celsius + 273.15;

        // Exibição dos resultados
        String resultado = "Práticas\n";
        resultado += "Temperatura em Celsius: " + celsius + " °C\n";
        resultado += "Temperatura em Fahrenheit: " + fahrenheit + " °F\n";
        resultado += "Temperatura em Kelvin: " + kelvin + " K";

        JOptionPane.showMessageDialog(null, resultado);
    }
}