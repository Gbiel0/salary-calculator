package com.github.project.model;

import java.text.NumberFormat;
import java.util.Locale;

import com.github.project.contract.SalaryData;
import com.github.project.exception.ErrorMessage;
import com.github.project.exception.IllegalSalaryPerHourInput;
import com.github.project.exception.IllegalWorkedHourInput;
import com.github.project.contract.BinaryCalculator;
import com.github.project.contract.UnaryCalculator;

/**
 * Implementação de {@link SalaryData} responsável por encapsular a lógica de cálculo salarial.
 *
 * <p>A partir do salário por hora e das horas trabalhadas no mês, esta classe calcula
 * o salário bruto e aplica os descontos obrigatórios, retornando o salário líquido
 * formatado na moeda brasileira (BRL).</p>
 *
 * <p>Descontos aplicados sobre o salário bruto:</p>
 * <ul>
 *     <li>Imposto de Renda (IR): 11%</li>
 *     <li>INSS: 8%</li>
 *     <li>Sindicato: 5%</li>
 * </ul>
 *
 * @author Gabriel Garcia
 * @version 1.0
 * @since 07/03/2026
 * @see SalaryData
 * @see BinaryCalculator
 * @see UnaryCalculator
 */
public class Salary implements SalaryData {

    /** Salário recebido pelo cliente por hora trabalhada. */
    private final double salarioPorHora;

    /** Total de horas trabalhadas pelo cliente no mês. */
    private final double horasTrabalhadas;

    /**
     * Constrói uma instância de {@code Salary} com os dados salariais do cliente.
     *
     * @param salarioPorHora    valor recebido por hora trabalhada; deve ser maior que zero
     * @param horasTrabalhadas  total de horas trabalhadas no mês; deve ser maior que zero
     * @throws IllegalSalaryPerHourInput se {@code salarioPorHora} for menor ou igual a zero
     * @throws IllegalWorkedHourInput    se {@code horasTrabalhadas} for menor ou igual a zero
     */
    public Salary(double salarioPorHora, double horasTrabalhadas) {
        if(salarioPorHora <= 0) throw new IllegalSalaryPerHourInput(ErrorMessage.SALARY_PER_HOUR_ERROR);
        if(horasTrabalhadas <= 0) throw new IllegalWorkedHourInput(ErrorMessage.WORKED_HOUR_ERROR);

        this.salarioPorHora = salarioPorHora;
        this.horasTrabalhadas = horasTrabalhadas;
    }

    /** Calcula o salário bruto multiplicando o salário por hora pelas horas trabalhadas. */
    protected static BinaryCalculator salarioBrutoCalculado = (x, y) -> x * y;

    /** Calcula o desconto do Imposto de Renda (IR) equivalente a 11% do salário bruto. */
    protected static UnaryCalculator impostoDeRendaCalculado = (x) -> x * 0.11;

    /** Calcula o desconto do INSS equivalente a 8% do salário bruto. */
    protected static UnaryCalculator inssCalculado = (x) -> x * 0.08;

    /** Calcula o desconto do sindicato equivalente a 5% do salário bruto. */
    protected static UnaryCalculator sindicatoCalculado = (x) -> x * 0.05;

    /** Calcula o salário líquido deduzindo IR, INSS e sindicato do salário bruto. */
    protected static UnaryCalculator salarioLiquidoCalculado = (x) -> x - (
            Salary.impostoDeRendaCalculado.unaryOperation(x) +
                    Salary.inssCalculado.unaryOperation(x) +
                    Salary.sindicatoCalculado.unaryOperation(x));

    /**
     * Retorna o calculador de salário bruto.
     *
     * @return {@link BinaryCalculator} que multiplica salário por hora pelas horas trabalhadas
     */
    @Override
    public BinaryCalculator salarioBruto() {
        return salarioBrutoCalculado;
    }

    /**
     * Retorna o calculador do desconto de Imposto de Renda.
     *
     * @return {@link UnaryCalculator} que aplica 11% sobre o salário bruto
     */
    @Override
    public UnaryCalculator impostoDeRenda() {
        return impostoDeRendaCalculado;
    }

    /**
     * Retorna o calculador do desconto do INSS.
     *
     * @return {@link UnaryCalculator} que aplica 8% sobre o salário bruto
     */
    @Override
    public UnaryCalculator inss() {
        return inssCalculado;
    }

    /**
     * Retorna o calculador do desconto do sindicato.
     *
     * @return {@link UnaryCalculator} que aplica 5% sobre o salário bruto
     */
    @Override
    public UnaryCalculator sindicato() {
        return sindicatoCalculado;
    }

    /**
     * Retorna o calculador do salário líquido.
     *
     * @return {@link UnaryCalculator} que deduz IR, INSS e sindicato do salário bruto
     */
    @Override
    public UnaryCalculator salarioLiquido() {
        return salarioLiquidoCalculado;
    }

    public String getFormattedCurrency(double m) {
        /** Formatador local de moeda brasileira (BRL) para exibição dos valores calculados. */
        NumberFormat BR_CURRENCY = NumberFormat.getCurrencyInstance(Locale.of("pt", "BR"));

        return BR_CURRENCY.format(m);
    }

    /**
     * Retorna uma representação textual do demonstrativo salarial completo,
     * com todos os valores formatados na moeda brasileira (BRL).
     *
     * @return demonstrativo contendo salário bruto, descontos aplicados e salário líquido
     */
    @Override
    public String toString() {
        double bruto = salarioBruto().binaryOperation(salarioPorHora, horasTrabalhadas);
        double ir    = impostoDeRenda().unaryOperation(bruto);
        double inss  = inss().unaryOperation(bruto);
        double sind  = sindicato().unaryOperation(bruto);
        double liq   = salarioLiquido().unaryOperation(bruto);

        return "+ Salário Bruto : "   + getFormattedCurrency(bruto) + System.lineSeparator() +
                "- IR (11%) : "        + getFormattedCurrency(ir)    + System.lineSeparator() +
                "- INSS (8%) : "       + getFormattedCurrency(inss)  + System.lineSeparator() +
                "- Sindicato (5%) : "  + getFormattedCurrency(sind)  + System.lineSeparator() +
                "= Salário Líquido : " + getFormattedCurrency(liq)   + System.lineSeparator();
    }
}
