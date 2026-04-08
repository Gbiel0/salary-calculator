package com.github.project.main;

import com.github.project.model.Client;

import java.util.Scanner;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Ponto de entrada da aplicação salary-calculator.
 *
 * <p>Inicializa o {@link Scanner} para leitura do console e delega a coleta
 * de dados e exibição do demonstrativo salarial para {@link Client}.</p>
 *
 * <p>Todas as exceções do tipo {@link IllegalArgumentException} — incluindo
 * suas subclasses customizadas — são capturadas aqui e exibidas no console
 * de erros, encerrando a aplicação de forma controlada.</p>
 *
 * @author Gabriel Garcia
 * @version 1.0
 * @since 07/03/2026
 * @see Client
 */
public class Main {
    private static final Logger logger = LoggerFactory.getLogger(Main.class);

    /**
     * Método principal da aplicação.
     *
     * <p>Abre um {@link Scanner} via try-with-resources, garantindo o fechamento
     * automático do recurso ao final da execução, e invoca
     * {@link Client#mostrarInformacoesDeSalario(Scanner)} para processar
     * a entrada do usuário.</p>
     *
     * @param args argumentos de linha de comando (não utilizados)
     * @throws IllegalArgumentException se os dados informados pelo usuário forem inválidos
     */
    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)) {
            Client.mostrarInformacoesDeSalario(sc);
        } catch(IllegalArgumentException e) {
            logger.error("Erro no processo de info.: ", e);
        }
    }
}