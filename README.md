# 💰 Salary Calculator

Aplicação Java para cálculo de salário líquido com base no salário por hora e nas horas trabalhadas no mês, aplicando os descontos de Imposto de Renda, INSS e Sindicato.

---

## 🧾 Sobre o Projeto

A partir de dois dados informados pelo usuário no console — salário por hora e horas trabalhadas no mês — a aplicação calcula e exibe o demonstrativo salarial completo:

| Descrição         | Percentual |
|-------------------|------------|
| Salário Bruto     | —          |
| Imposto de Renda  | 11%        |
| INSS              | 8%         |
| Sindicato         | 5%         |
| **Salário Líquido** | —        |

---

## 🛠️ Tecnologias

- [Java SE 19](https://www.oracle.com/java/technologies/javase/jdk19-archive-downloads.html)
- [Apache Maven](https://maven.apache.org/)
- [JUnit Jupiter 5.10.3](https://junit.org/junit5/)

---

## 📁 Estrutura do Projeto
```
salary-calculator/
├── src/
│   ├── main/
│   │   └── java/com/github/project/
│   │       ├── contract/
│   │       │   ├── BinaryCalculator.java
│   │       │   ├── UnaryCalculator.java
│   │       │   └── SalaryData.java
│   │       ├── exception/
│   │       │   ├── ErrorMessage.java
│   │       │   ├── IllegalInputArgument.java
│   │       │   ├── IllegalSalaryPerHourInput.java
│   │       │   └── IllegalWorkedHourInput.java
│   │       ├── model/
│   │       │   ├── Client.java
│   │       │   └── Salary.java
│   │       └── main/
│   │           └── Main.java
│   └── test/
│       └── java/
│           └── SalaryTest.java
└── pom.xml
```

---

## ✅ Pré-requisitos

Antes de começar, certifique-se de ter instalado em sua máquina:

- [JDK 11](https://www.oracle.com/java/technologies/javase/jdk11-archive-downloads.html) ou superior
- [Apache Maven 3.6+](https://maven.apache.org/download.cgi)

Para verificar as instalações, execute no terminal:
```bash
java -version
mvn -version
```

---

## ▶️ Como Executar

**1. Clone o repositório:**
```bash
git clone https://github.com/Gbiel0/salary-calculator.git
```

**2. Acesse a pasta do projeto:**
```bash
cd salary-calculator
```

**3. Compile o projeto:**
```bash
mvn compile
```

**4. Execute a aplicação:**
```bash
mvn exec:java -Dexec.mainClass="com.github.project.main.Main"
```

**5. Siga as instruções no console:**
```
Digite seu salário por hora: 50
Digite suas horas trabalhadas no mês: 160

+ Salário Bruto :    R$ 8.000,00
- IR (11%) :         R$ 880,00
- INSS (8%) :        R$ 640,00
- Sindicato (5%) :   R$ 400,00
= Salário Líquido :  R$ 6.080,00
```

---

## 🧪 Como Executar os Testes

**Execute todos os testes com:**
```bash
mvn test
```

**Os testes cobrem os seguintes cenários:**

| Teste | Descrição |
|-------|-----------|
| `salarioBrutoDeveSerCalculadoCorretamente` | Valida o cálculo do salário bruto |
| `impostoDeRendaDeveSerOnzePorCento` | Valida o desconto de 11% de IR |
| `inssDeveSerOitoPorCento` | Valida o desconto de 8% do INSS |
| `sindicatoDeveSerCincoPorCento` | Valida o desconto de 5% do Sindicato |
| `salarioLiquidoDeveDescontarTodosOsEncargos` | Valida o salário líquido final |
| `oValorDoSalarioPorHoraNaoPodeSerNegativo` | Valida rejeição de salário por hora inválido |
| `asHorasTrabalhadasNaoPodemSerNegativa` | Valida rejeição de horas trabalhadas inválidas |

---

## ⚠️ Tratamento de Erros

A aplicação trata os seguintes casos de entrada inválida:

| Situação | Exceção lançada |
|----------|-----------------|
| Salário por hora ≤ 0 | `IllegalSalaryPerHourInput` |
| Horas trabalhadas ≤ 0 | `IllegalWorkedHourInput` |
| Entrada não numérica | `IllegalInputArgument` |

---

## 👤 Autor

**Gabriel Garcia**  
Feito com Java.
