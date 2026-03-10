package com.github.project.model;

import com.github.project.exception.ErrorMessage;
import com.github.project.exception.IllegalInputArgument;

import java.util.Scanner;

/**
 * Classe responsável pela entrada de dados do usuário via console e pela
 * exibição do demonstrativo salarial calculado.
 *
 * @author Gabriel Garcia
 * @version 1.0
 * @since 10/03/2026
 */
public class Client {

    /** Impede a instanciação desta classe utilitária. */
    private Client() {}

    /**
     * Solicita ao usuário o salário por hora e o total de horas trabalhadas no mês,
     * calcula os descontos aplicáveis e exibe o demonstrativo salarial completo no console.
     *
     * <p>Os seguintes valores são calculados e exibidos:</p>
     * <ul>
     *     <li>Salário bruto</li>
     *     <li>Imposto de Renda (IR): 11%</li>
     *     <li>INSS: 8%</li>
     *     <li>Sindicato: 5%</li>
     *     <li>Salário líquido</li>
     * </ul>
     *
     * @param sc {@link Scanner} utilizado para leitura da entrada do usuário
     * @throws IllegalInputArgument      se o usuário inserir um valor não numérico
     * @throws IllegalSalaryPerHourInput se o salário por hora for menor ou igual a zero
     * @throws IllegalWorkedHourInput    se as horas trabalhadas forem menores ou iguais a zero
     * @see Salary
     */
    public static void mostrarInformacoesDeSalario(Scanner sc) {
        try {
            System.out.print("Digite seu salário por hora: ");
            double salarioHora = Double.parseDouble(sc.nextLine());

            System.out.print("Digite suas horas trabalhadas no mês: ");
            double trabalhoHoras = Double.parseDouble(sc.nextLine());

            System.out.println();

            Salary sal = new Salary(salarioHora, trabalhoHoras);
            System.out.print(sal);
        } catch(NumberFormatException e) {
            throw new IllegalInputArgument(ErrorMessage.INPUT_ERROR);
        }
    }
}
