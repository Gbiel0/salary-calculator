import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.github.project.model.Salary;
import com.github.project.exception.IllegalWorkedHourInput;
import com.github.project.exception.IllegalSalaryPerHourInput;

/**
 * Classe de testes unitários para validar a lógica de cálculo salarial implementada em {@link Salary}.
 *
 * <p>Os testes cobrem as operações matemáticas de cada desconto aplicado ao salário bruto,
 * garantindo que o salário líquido seja calculado corretamente, além de validar as restrições
 * de entrada de dados no construtor da classe.</p>
 *
 * <p>Valores de referência utilizados nos testes:</p>
 * <ul>
 *     <li>Salário por hora: R$ 50,00</li>
 *     <li>Horas trabalhadas: 160h</li>
 *     <li>Salário bruto: R$ 8.000,00</li>
 * </ul>
 *
 * @author Gabriel Garcia
 * @version 1.0
 * @since 10/03/2026
 * @see Salary
 * @see IllegalSalaryPerHourInput
 * @see IllegalWorkedHourInput
 */
class SalaryTest {

    private final Salary salary = new Salary(50.0, 160.0);

    /**
     * Verifica se o salário bruto é calculado corretamente pela multiplicação
     * entre o salário por hora e as horas trabalhadas.
     *
     * <p>Exemplo: R$ 50,00 × 160h = R$ 8.000,00</p>
     */
    @Test
    public void salarioBrutoDeveSerCalculadoCorretamente() {
        assertEquals(8000.0, salary.salarioBruto().binaryOperation(50.0, 160.0), 0.001);
    }

    /**
     * Verifica se o imposto de renda corresponde a 11% do salário bruto.
     *
     * <p>Exemplo: R$ 8.000,00 × 11% = R$ 880,00</p>
     */
    @Test
    public void impostoDeRendaDeveSerOnzePorCento() {
        assertEquals(880.0, salary.impostoDeRenda().unaryOperation(8000.0), 0.001);
    }

    /**
     * Verifica se a contribuição ao INSS corresponde a 8% do salário bruto.
     *
     * <p>Exemplo: R$ 8.000,00 × 8% = R$ 640,00</p>
     */
    @Test
    public void inssDeveSerOitoPorCento() {
        assertEquals(640.0, salary.inss().unaryOperation(8000.0), 0.001);
    }

    /**
     * Verifica se a contribuição ao sindicato corresponde a 5% do salário bruto.
     *
     * <p>Exemplo: R$ 8.000,00 × 5% = R$ 400,00</p>
     */
    @Test
    public void sindicatoDeveSerCincoPorCento() {
        assertEquals(400.0, salary.sindicato().unaryOperation(8000.0), 0.001);
    }

    /**
     * Verifica se o salário líquido é calculado corretamente após a dedução
     * de todos os encargos (IR, INSS e sindicato).
     *
     * <p>Exemplo: R$ 8.000,00 - (R$ 880,00 + R$ 640,00 + R$ 400,00) = R$ 6.080,00</p>
     */
    @Test
    public void salarioLiquidoDeveDescontarTodosOsEncargos() {
        assertEquals(6080.0, salary.salarioLiquido().unaryOperation(8000.0), 0.001);
    }

    /**
     * Verifica se {@link IllegalWorkedHourInput} é lançada quando as horas trabalhadas
     * informadas no construtor são negativas ou iguais a zero.
     *
     * @see IllegalWorkedHourInput
     */
    @Test
    void oValorDoSalarioPorHoraNaoPodeSerNegativo() {
        assertThrows(IllegalWorkedHourInput.class, () -> new Salary(1.0, -8.0));
    }

    /**
     * Verifica se {@link IllegalSalaryPerHourInput} é lançada quando o salário por hora
     * informado no construtor é negativo ou igual a zero.
     *
     * @see IllegalSalaryPerHourInput
     */
    @Test
    void asHorasTrabalhadasNaoPodemSerNegativa() {
        assertThrows(IllegalSalaryPerHourInput.class, () -> new Salary(-10.0, 1.0));
    }
}
