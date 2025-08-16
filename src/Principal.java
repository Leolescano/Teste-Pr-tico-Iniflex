import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.Period;
import java.text.DecimalFormat;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

public class Principal {
    public static void main(String[] args) {

        DecimalFormat numberFormatter = new DecimalFormat("#,##0.00");
        QuadroFuncionarios quadroFuncionarios = new  QuadroFuncionarios();

        // 3.1 – Inserir todos os funcionários
        Utils.carregarQuadroFuncinarios(quadroFuncionarios);

        // 3.2 – Remover o funcionário “João” da lista
        if (quadroFuncionarios.removerFuncionario("João")) {
            System.out.println("O funcionário João foi removido com sucesso do quadro de funcionários!");
        } else {
            System.out.println("O funcionário João não foi encontrado no quadro de funcionários!");
        }
        System.out.println("********************************************************************************************\n");

        // 3.3 – Imprimir todos os funcionários
        System.out.println("Lista de funcionários:");
        quadroFuncionarios.imprimirFuncionarios();
        System.out.println("********************************************************************************************\n");

        // 3.4 – Aumento de 10% no salário de todos os funcionários
        for (Funcionario funcionario : quadroFuncionarios.getFuncionarios()) {
            if (funcionario.aumentarSalario(10)) {
                System.out.printf("Salário de %s aumentado em %.2f%%, salário passou para R$ %s%n", funcionario.getNome(), 10.00, numberFormatter.format(funcionario.getSalario()));
            } else {
                System.out.printf("Não foi possível aumentar o salário de %s, a porcentagem de aumento não pode ser menor ou igual a zero.%n", funcionario.getNome());
            }
        }
        System.out.println("********************************************************************************************\n");

        // 3.5 – Agrupar funcionários por função
        var funcionariosPorFuncao = quadroFuncionarios.agruparPorFuncao();


        // 3.6 – Imprimir funcionários agrupados por função
        System.out.println("Funcionários agrupados por função:");
        for (Map.Entry<Funcao, List<Funcionario>> entry : funcionariosPorFuncao.entrySet()) {
            System.out.println("Função: " + entry.getKey());
            for (Funcionario funcionario : entry.getValue()) {
                System.out.println("  - " + funcionario.getNome());
            }
        }
        System.out.println("********************************************************************************************\n");

        // 3.8 – Imprimir aniversariantes dos meses 10 e 12
        System.out.println("Funcionários que faz Aniversario em Outubro e Dezembro:");
        quadroFuncionarios.getFuncionarios().stream()
            .filter(funcionario -> funcionario.getDataNascimento().getMonthValue() == 10 || funcionario.getDataNascimento().getMonthValue() == 12)
            .forEach(funcionario -> System.out.println(funcionario.getNome()));
        System.out.println("********************************************************************************************\n");

        // 3.9 – Imprimir funcionário com maior idade
        System.out.println("Funcionário com maior idade:");
        Funcionario maisVelho = quadroFuncionarios.getFuncionarios().stream()
            .min(Comparator.comparing(Funcionario::getDataNascimento))
            .orElse(null);
        if (maisVelho != null) {
            int idade = Period.between(maisVelho.getDataNascimento(), LocalDate.now()).getYears();
            System.out.println("Nome: " + maisVelho.getNome() + ", Idade: " + idade);
        }
        System.out.println("********************************************************************************************\n");

        // 3.10 – Imprimir lista de funcionários por ordem alfabética
        Utils.ordenarPorAlfabeto(quadroFuncionarios.getFuncionarios());
        System.out.println("********************************************************************************************\n");

        // 3.11 – Imprimir total dos salários
        System.out.println("Total dos salários:");
        var totalSalarios = Utils.calcularTotalSalarios(quadroFuncionarios.getFuncionarios());
        System.out.println("R$ " + numberFormatter.format(totalSalarios));
        System.out.println("********************************************************************************************\n");

        // 3.12 – Imprimir quantos salários mínimos ganha cada funcionário
        System.out.println("Salários mínimos (R$ 1.212,00) por funcionário:");

        for (Funcionario funcionario : quadroFuncionarios.getFuncionarios()) {
            BigDecimal salariosMinimos = funcionario.getSalario().divide(Funcionario.SALARIO_MINIMO, 2, RoundingMode.HALF_UP);
            System.out.println(funcionario.getNome() + " ganha " + salariosMinimos + " salários mínimos.");
        }
        System.out.println();
    }
}
