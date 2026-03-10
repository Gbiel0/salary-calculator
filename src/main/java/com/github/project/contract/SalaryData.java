package com.github.project.contract;

/**
 * Interface SalaryData para criar contratos com o objetivo de calcular o salário bruto do cliente e seus descontos
 * e ao final exibir seu salário líquido.
 *
 * @author Gabriel Garcia
 * @version 1.0
 * @since 07/03/2026
 */
public interface SalaryData {
    BinaryCalculator salarioBruto();
    UnaryCalculator impostoDeRenda();
    UnaryCalculator inss();
    UnaryCalculator sindicato();
    UnaryCalculator salarioLiquido();
}
