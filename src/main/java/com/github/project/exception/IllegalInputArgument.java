package com.github.project.exception;

/**
 * Exceção lançada quando o usuário insere um valor não numérico durante a leitura
 * de dados pelo console, onde apenas números são aceitos.
 *
 * <p>Esta é uma exceção customizada que estende {@link IllegalArgumentException},
 * permitindo que seja capturada tanto de forma específica quanto genérica no fluxo
 * de tratamento de erros da aplicação.</p>
 *
 * @author Gabriel Garcia
 * @version 1.0
 * @since 07/03/2026
 * @see IllegalArgumentException
 * @see IllegalSalaryPerHourInput
 * @see IllegalWorkedHourInput
 */
public class IllegalInputArgument extends IllegalArgumentException {

    /**
     * Constrói uma instância de {@code IllegalInputArgument} com a mensagem de erro especificada.
     *
     * @param message mensagem descritiva do erro ocorrido
     */
    public IllegalInputArgument(String message) {
        super(message);
    }
}
