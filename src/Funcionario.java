import java.math.BigDecimal;
import java.time.LocalDate;

public class Funcionario extends Pessoa {
    private BigDecimal salario;
    private String funcao;

    public Funcionario(String nome, LocalDate dataNascimento, BigDecimal salario, String funcao) {
        super(nome, dataNascimento);
        this.salario = salario;
        this.funcao = funcao;
    }

    // Getters
    public BigDecimal getSalario() {
        return salario;
    }

    public String getFuncao() {
        return funcao;
    }

    // Setters
    public void setSalario(BigDecimal salario) {
        this.salario = salario;
    }

    // Método para formatar salário
    public String getSalarioFormatado() {
        return String.format("%,.2f", salario).replace(",", "X").replace(".", ",").replace("X", ".");
    }

    // Método para calcular salários mínimos
    public String getSalariosMinimos() {
        BigDecimal salarioMinimo = new BigDecimal("1212.00");
        BigDecimal quantidade = salario.divide(salarioMinimo, 2, BigDecimal.ROUND_HALF_UP);
        return String.format("%.2f", quantidade).replace(".", ",");
    }
}