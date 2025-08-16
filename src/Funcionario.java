import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Funcionario extends Pessoa {
    private BigDecimal salario;
    private Funcao funcao;
    public static final BigDecimal SALARIO_MINIMO = new BigDecimal("1212.00");

    public Funcionario(String nome, LocalDate dataNascimento, BigDecimal salario, Funcao funcao) {
        super(nome, dataNascimento);
        if (salario.compareTo(SALARIO_MINIMO) < 0) {
            throw new IllegalArgumentException("O salário não pode ser menor que um salário mínimo (R$ " + SALARIO_MINIMO + ").");
        }
        this.salario = salario;
        this.funcao = funcao;
    }

    public BigDecimal getSalario() {
        return salario;
    }

    public void setSalario(BigDecimal salario) {
        if (salario.compareTo(SALARIO_MINIMO) < 0) {
            throw new IllegalArgumentException("O salário não pode ser menor que o salário mínimo (R$ " + SALARIO_MINIMO + ").");
        }
        this.salario = salario;
    }

    public Funcao getFuncao() {
        return funcao;
    }

    public void setFuncao(Funcao funcao) {
        this.funcao = funcao;
    }

    @Override
    public String toString() {
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        DecimalFormat numberFormatter = new DecimalFormat("#,##0.00");
        return  "Nome: " + getNome() +
                ", Data Nascimento: " + getDataNascimento().format(dateFormatter) +
                ", Salário: R$ " + numberFormatter.format(this.salario) +
                ", Função: " + this.funcao;
    }

    public boolean aumentarSalario(double porcentagem) {
        if (porcentagem <= 0) {
            return false;
        }
        BigDecimal aumento = new BigDecimal((porcentagem / 100.0) + 1);
        this.salario = this.salario.multiply(aumento);
        return true;
    }
}
