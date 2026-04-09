import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.LinkedHashMap;

public class Principal {
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final DecimalFormat SALARY_FORMATTER = createSalaryFormatter();
    private static final DecimalFormat SALARY_COUNT_FORMATTER = createSalaryCountFormatter();
    private static final BigDecimal SALARIO_MINIMO = new BigDecimal("1212.00");

    public static void main(String[] args) {
        List<Funcionario> funcionarios = new ArrayList<>();

        funcionarios.add(new Funcionario("Maria", LocalDate.of(2000, 10, 18), new BigDecimal("2009.44"), "Operador"));
        funcionarios.add(new Funcionario("João", LocalDate.of(1990, 5, 12), new BigDecimal("2284.38"), "Operador"));
        funcionarios.add(new Funcionario("Caio", LocalDate.of(1961, 7, 2), new BigDecimal("9836.14"), "Coordenador"));
        funcionarios.add(new Funcionario("Miguel", LocalDate.of(1988, 12, 10), new BigDecimal("19119.88"), "Diretor"));
        funcionarios.add(new Funcionario("Alice", LocalDate.of(1995, 1, 5), new BigDecimal("2234.68"), "Recepcionista"));
        funcionarios.add(new Funcionario("Heitor", LocalDate.of(1999, 10, 15), new BigDecimal("1582.72"), "Operador"));
        funcionarios.add(new Funcionario("Arthur", LocalDate.of(1993, 3, 19), new BigDecimal("4071.84"), "Contador"));
        funcionarios.add(new Funcionario("Laura", LocalDate.of(1994, 8, 31), new BigDecimal("3017.45"), "Gerente"));
        funcionarios.add(new Funcionario("Heloisa", LocalDate.of(2003, 5, 24), new BigDecimal("1606.85"), "Eletricista"));
        funcionarios.add(new Funcionario("Helena", LocalDate.of(1996, 9, 20), new BigDecimal("2799.93"), "Eletricista"));

        removerFuncionario(funcionarios, "João");

        System.out.println("3.3 - Funcionários:");
        imprimirFuncionarios(funcionarios);

        aumentarSalarios(funcionarios);

        System.out.println();
        System.out.println("3.4 - Funcionários com 10% de aumento:");
        imprimirFuncionarios(funcionarios);

        Map<String, List<Funcionario>> funcionariosPorFuncao = agruparPorFuncao(funcionarios);

        System.out.println();
        System.out.println("3.5/3.6 - Funcionários agrupados por função:");
        for (Map.Entry<String, List<Funcionario>> entrada : funcionariosPorFuncao.entrySet()) {
            String funcao = entrada.getKey();
            List<Funcionario> listaFuncionarios = entrada.getValue();
            System.out.println(funcao + ":");
            for (Funcionario funcionario : listaFuncionarios) {
                System.out.println(formatarFuncionario(funcionario));
            }
        }

        System.out.println();
        System.out.println("3.8 - Funcionários que fazem aniversário nos meses 10 e 12:");
        for (Funcionario funcionario : funcionarios) {
            int mes = funcionario.getDataNascimento().getMonthValue();
            if (mes == 10 || mes == 12) {
                System.out.println(formatarFuncionario(funcionario));
            }
        }

        System.out.println();
        Funcionario funcionarioMaisVelho = encontrarFuncionarioMaisVelho(funcionarios);
        int idade = Period.between(funcionarioMaisVelho.getDataNascimento(), LocalDate.now()).getYears();
        System.out.println("3.9 - Funcionário com maior idade:");
        System.out.println(funcionarioMaisVelho.getNome() + " - " + idade + " anos");

        System.out.println();
        System.out.println("3.10 - Funcionários em ordem alfabética:");
        List<Funcionario> funcionariosOrdenados = new ArrayList<>(funcionarios);
        Collections.sort(funcionariosOrdenados, (a, b) -> a.getNome().compareToIgnoreCase(b.getNome()));
        imprimirFuncionarios(funcionariosOrdenados);

        BigDecimal totalSalarios = somarSalarios(funcionarios);

        System.out.println();
        System.out.println("3.11 - Total dos salários:");
        System.out.println(formatarValor(totalSalarios));

        System.out.println();
        System.out.println("3.12 - Quantos salários mínimos cada funcionário ganha:");
        for (Funcionario funcionario : funcionarios) {
            BigDecimal quantidadeSalariosMinimos = funcionario.getSalario().divide(SALARIO_MINIMO, 2, RoundingMode.HALF_UP);
            System.out.println(funcionario.getNome() + " - " + SALARY_COUNT_FORMATTER.format(quantidadeSalariosMinimos) + " salários mínimos");
        }
    }

    private static void imprimirFuncionarios(List<Funcionario> funcionarios) {
        for (Funcionario funcionario : funcionarios) {
            System.out.println(formatarFuncionario(funcionario));
        }
    }

    private static void removerFuncionario(List<Funcionario> funcionarios, String nome) {
        funcionarios.removeIf(funcionario -> funcionario.getNome().equals(nome));
    }

    private static void aumentarSalarios(List<Funcionario> funcionarios) {
        for (Funcionario funcionario : funcionarios) {
            BigDecimal novoSalario = funcionario.getSalario().multiply(new BigDecimal("1.10"));
            funcionario.setSalario(novoSalario);
        }
    }

    private static Map<String, List<Funcionario>> agruparPorFuncao(List<Funcionario> funcionarios) {
        Map<String, List<Funcionario>> funcionariosPorFuncao = new LinkedHashMap<>();
        for (Funcionario funcionario : funcionarios) {
            String funcao = funcionario.getFuncao();
            if (!funcionariosPorFuncao.containsKey(funcao)) {
                funcionariosPorFuncao.put(funcao, new ArrayList<>());
            }
            funcionariosPorFuncao.get(funcao).add(funcionario);
        }
        return funcionariosPorFuncao;
    }

    private static Funcionario encontrarFuncionarioMaisVelho(List<Funcionario> funcionarios) {
        Funcionario maisVelho = funcionarios.get(0);
        for (Funcionario funcionario : funcionarios) {
            if (funcionario.getDataNascimento().isBefore(maisVelho.getDataNascimento())) {
                maisVelho = funcionario;
            }
        }
        return maisVelho;
    }

    private static BigDecimal somarSalarios(List<Funcionario> funcionarios) {
        BigDecimal total = BigDecimal.ZERO;
        for (Funcionario funcionario : funcionarios) {
            total = total.add(funcionario.getSalario());
        }
        return total;
    }

    private static String formatarFuncionario(Funcionario funcionario) {
        return funcionario.getNome() + " | "
                + funcionario.getDataNascimento().format(DATE_FORMATTER) + " | "
                + formatarValor(funcionario.getSalario()) + " | "
                + funcionario.getFuncao();
    }

    private static String formatarValor(BigDecimal valor) {
        return SALARY_FORMATTER.format(valor);
    }

    private static DecimalFormat createSalaryFormatter() {
        DecimalFormatSymbols symbols = DecimalFormatSymbols.getInstance(Locale.forLanguageTag("pt-BR"));
        return new DecimalFormat("#,##0.00", symbols);
    }

    private static DecimalFormat createSalaryCountFormatter() {
        DecimalFormatSymbols symbols = DecimalFormatSymbols.getInstance(Locale.forLanguageTag("pt-BR"));
        return new DecimalFormat("0.00", symbols);
    }
}