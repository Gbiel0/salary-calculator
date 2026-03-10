package com.github.project.contract;

/**
 * Interface funcional para operações matemáticas que envolvem dois operandos.
 *
 * <p>Por ser anotada com {@link FunctionalInterface}, pode ser utilizada como
 * alvo de expressões lambda e method references, permitindo a definição concisa
 * de operações binárias como o cálculo do salário bruto a partir de dois valores.</p>
 *
 * <p>Exemplo de uso com lambda:</p>
 * <pre>{@code
 * BinaryCalculator salarioBruto = (x, y) -> x * y;
 * double bruto = salarioBruto.binaryOperation(50.0, 160.0); // 8000.0
 * }</pre>
 *
 * @author Gabriel Garcia
 * @version 1.0
 * @since 07/03/2026
 * @see UnaryCalculator
 * @see FunctionalInterface
 */
@FunctionalInterface
public interface BinaryCalculator {

    /**
     * Executa uma operação matemática sobre dois operandos.
     *
     * @param a primeiro operando
     * @param b segundo operando
     * @return resultado da operação
     */
    double binaryOperation(double a, double b);
}