package com.mycompany.PaulaAV1;

import javax.swing.JOptionPane;

public class PaulaAV1 {
    public static void main(String[] args) {
        // Entrada das 8 notas anuais
        double[] notas = new double[8];
        for (int i = 0; i < 8; i++) {
            notas[i] = Double.parseDouble(JOptionPane.showInputDialog("Digite a nota " + (i + 1)));
        }

        // Cálculo das médias bimestrais
        double media1Bimestre = (notas[0] + notas[1]) / 2;
        double media2Bimestre = (notas[2] + notas[3]) / 2;
        double media3Bimestre = (notas[4] + notas[5]) / 2;
        double media4Bimestre = (notas[6] + notas[7]) / 2;

        // Cálculo das médias semestrais
        double media1Semestre = (media1Bimestre + media2Bimestre) / 2;
        double media2Semestre = (media3Bimestre + media4Bimestre) / 2;

        // Cálculo da média final
        double mediaFinal = (media1Semestre + media2Semestre) / 2;

        // Exibição dos resultados
        String resultado = "Práticas\n";
        resultado += "1o Bimestre: " + media1Bimestre + "\n";
        resultado += "2o Bimestre: " + media2Bimestre + "\n";
        resultado += "1o Semestre: " + media1Semestre + "\n";
        resultado += "----------------------\n";
        resultado += "3o Bimestre: " + media3Bimestre + "\n";
        resultado += "4o Bimestre: " + media4Bimestre + "\n";
        resultado += "2o Semestre: " + media2Semestre + "\n";
        resultado += "-----------------------\n";
        resultado += "Média Final: " + mediaFinal;

        JOptionPane.showMessageDialog(null, resultado);
    }
}