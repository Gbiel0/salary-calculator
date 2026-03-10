package com.github.project.contract;

/**
 * Interface funcional para operações matemáticas que envolvem um único operando.
 *
 * <p>Por ser anotada com {@link FunctionalInterface}, pode ser utilizada como
 * alvo de expressões lambda e method references, permitindo a definição concisa
 * de operações unárias como descontos aplicados sobre um único valor.</p>
 *
 * <p>Exemplo de uso com lambda:</p>
 * <pre>{@code
 * UnaryCalculator impostoDeRenda = (x) -> x * 0.11;
 * double desconto = impostoDeRenda.unaryOperation(8000.0); // 880.0
 * }</pre>
 *
 * @author Gabriel Garcia
 * @version 1.0
 * @since 07/03/2026
 * @see BinaryCalculator
 * @see FunctionalInterface
 */
@FunctionalInterface
public interface UnaryCalculator {

    /**
     * Executa uma operação matemática sobre um único operando.
     *
     * @param a valor sobre o qual a operação será aplicada
     * @return resultado da operação
     */
    double unaryOperation(double a);
}