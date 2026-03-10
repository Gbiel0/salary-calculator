package com.github.project.exception;

/**
 * Exceção lançada quando o salário por hora informado pelo usuário é inválido,
 * ou seja, menor ou igual a zero.
 *
 * <p>Esta é uma exceção customizada que estende {@link IllegalArgumentException},
 * permitindo que seja capturada tanto de forma específica quanto genérica no fluxo
 * de tratamento de erros da aplicação.</p>
 *
 * @author Gabriel Garcia
 * @version 1.0
 * @since 07/03/2026
 * @see IllegalArgumentException
 * @see IllegalWorkedHourInput
 */
public class IllegalSalaryPerHourInput extends IllegalArgumentException {

    /**
     * Constrói uma instância de {@code IllegalSalaryPerHourInput} com a mensagem de erro especificada.
     *
     * @param message mensagem descritiva do erro ocorrido
     */
    public IllegalSalaryPerHourInput(String message) {
        super(message);
    }
}
