import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

public class Principal {
    public static void main(String[] args) {
        // 3.1 - Inserir todos os funcionários
        List<Funcionario> funcionarios = new ArrayList<>();
        
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        
        funcionarios.add(new Funcionario("Maria", LocalDate.parse("18/10/2000", formatter), 
            new BigDecimal("2009.44"), "Operador"));
        funcionarios.add(new Funcionario("João", LocalDate.parse("12/05/1990", formatter), 
            new BigDecimal("2284.38"), "Operador"));
        funcionarios.add(new Funcionario("Caio", LocalDate.parse("02/05/1961", formatter), 
            new BigDecimal("9836.14"), "Coordenador"));
        funcionarios.add(new Funcionario("Miguel", LocalDate.parse("14/10/1988", formatter), 
            new BigDecimal("19119.88"), "Diretor"));
        funcionarios.add(new Funcionario("Alice", LocalDate.parse("05/01/1995", formatter), 
            new BigDecimal("2234.68"), "Recepcionista"));
        funcionarios.add(new Funcionario("Heitor", LocalDate.parse("19/11/1999", formatter), 
            new BigDecimal("1582.72"), "Operador"));
        funcionarios.add(new Funcionario("Arthur", LocalDate.parse("31/03/1993", formatter), 
            new BigDecimal("4071.84"), "Contador"));
        funcionarios.add(new Funcionario("Laura", LocalDate.parse("08/07/1994", formatter), 
            new BigDecimal("3017.45"), "Gerente"));
        funcionarios.add(new Funcionario("Heloísa", LocalDate.parse("24/05/2003", formatter), 
            new BigDecimal("1606.85"), "Eletricista"));
        funcionarios.add(new Funcionario("Helena", LocalDate.parse("02/09/1996", formatter), 
            new BigDecimal("2799.93"), "Gerente"));

        // 3.2 - Remover o funcionário "João"
        funcionarios.removeIf(func -> func.getNome().equals("João"));

        // 3.3 - Imprimir todos os funcionários
        System.out.println("=== 3.3 - LISTA DE FUNCIONÁRIOS ===");
        imprimirFuncionarios(funcionarios);

        // 3.4 - Aumento de 10% no salário
        System.out.println("\n=== 3.4 - APÓS AUMENTO DE 10% ===");
        funcionarios.forEach(func -> {
            BigDecimal novoSalario = func.getSalario().multiply(new BigDecimal("1.10"));
            func.setSalario(novoSalario);
        });
        imprimirFuncionarios(funcionarios);

        // 3.5 e 3.6 - Agrupar por função e imprimir
        System.out.println("\n=== 3.6 - FUNCIONÁRIOS AGRUPADOS POR FUNÇÃO ===");
        Map<String, List<Funcionario>> funcionariosPorFuncao = funcionarios.stream()
            .collect(Collectors.groupingBy(Funcionario::getFuncao));
        
        funcionariosPorFuncao.forEach((funcao, lista) -> {
            System.out.println("\n--- " + funcao + " ---");
            lista.forEach(func -> System.out.println("  " + func.getNome()));
        });

        // 3.8 - Aniversariantes dos meses 10 e 12
        System.out.println("\n=== 3.8 - ANIVERSARIANTES DOS MESES 10 E 12 ===");
        funcionarios.stream()
            .filter(func -> {
                int mes = func.getDataNascimento().getMonthValue();
                return mes == 10 || mes == 12;
            })
            .forEach(func -> System.out.println(func.getNome() + " - " + func.getDataNascimentoFormatada()));

        // 3.9 - Funcionário com maior idade
        System.out.println("\n=== 3.9 - FUNCIONÁRIO COM MAIOR IDADE ===");
        Funcionario maisVelho = funcionarios.stream()
            .min(Comparator.comparing(Pessoa::getDataNascimento))
            .orElse(null);
        
        if (maisVelho != null) {
            System.out.println("Nome: " + maisVelho.getNome() + 
                             ", Idade: " + maisVelho.getIdade() + " anos");
        }

        // 3.10 - Ordem alfabética
        System.out.println("\n=== 3.10 - FUNCIONÁRIOS EM ORDEM ALFABÉTICA ===");
        funcionarios.stream()
            .sorted(Comparator.comparing(Pessoa::getNome))
            .forEach(func -> System.out.println(func.getNome()));

        // 3.11 - Total dos salários
        System.out.println("\n=== 3.11 - TOTAL DOS SALÁRIOS ===");
        BigDecimal totalSalarios = funcionarios.stream()
            .map(Funcionario::getSalario)
            .reduce(BigDecimal.ZERO, BigDecimal::add);
        
        String totalFormatado = String.format("%,.2f", totalSalarios)
            .replace(",", "X").replace(".", ",").replace("X", ".");
        System.out.println("Total: R$ " + totalFormatado);

        // 3.12 - Salários mínimos
        System.out.println("\n=== 3.12 - SALÁRIOS MÍNIMOS ===");
        funcionarios.forEach(func -> {
            System.out.println(func.getNome() + ": " + func.getSalariosMinimos() + " salários mínimos");
        });
    }

    // Método auxiliar para imprimir funcionários
    private static void imprimirFuncionarios(List<Funcionario> funcionarios) {
        System.out.printf("%-10s %-15s %-15s %-15s%n", 
            "Nome", "Nascimento", "Salário", "Função");
        System.out.println("------------------------------------------------");
        
        for (Funcionario func : funcionarios) {
            System.out.printf("%-10s %-15s %-15s %-15s%n",
                func.getNome(),
                func.getDataNascimentoFormatada(),
                func.getSalarioFormatado(),
                func.getFuncao());
        }
    }
}