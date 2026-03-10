package com.github.project.exception;

/**
 * Classe utilitária que centraliza as mensagens de erro utilizadas pelas exceções customizadas da aplicação.
 *
 * <p>O uso desta classe evita a duplicação de mensagens espalhadas pelo código,
 * facilitando a manutenção e padronização das mensagens exibidas ao usuário no console.</p>
 *
 * <p>Esta classe não pode ser instanciada.</p>
 *
 * @author Gabriel Garcia
 * @version 1.0
 * @since 07/03/2026
 * @see IllegalSalaryPerHourInput
 * @see IllegalWorkedHourInput
 * @see IllegalInputArgument
 */
public class ErrorMessage {

    /**
     * Mensagem exibida quando o salário por hora informado é menor ou igual a zero.
     *
     * @see IllegalSalaryPerHourInput
     */
    public static final String SALARY_PER_HOUR_ERROR = "o salário por hora é igual ou está abaixo de zero.";

    /**
     * Mensagem exibida quando o total de horas trabalhadas informado é menor ou igual a zero.
     *
     * @see IllegalWorkedHourInput
     */
    public static final String WORKED_HOUR_ERROR = "a hora total inserida é igual ou está abaixo de zero.";

    /**
     * Mensagem exibida quando o usuário insere um valor não numérico no console.
     *
     * @see IllegalInputArgument
     */
    public static final String INPUT_ERROR = "digite apenas um número válido.";

    /** Impede a instanciação desta classe utilitária. */
    private ErrorMessage() {}
}
