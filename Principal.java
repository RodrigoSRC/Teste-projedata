import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.*;
import java.math.BigDecimal;

public class Principal {
    static final Object[][] dados = {
        {"Maria", 2000, 10, 18, "2009.44", "Operador"},
        {"João", 1990, 12, 15, "2284.38", "Operador"},
        {"Caio", 1961, 5, 2, "9836.14", "Coordenador"},
        {"Miguel", 1988, 10, 14, "19119.88", "Diretor"},
        {"Alice", 1995, 1, 5, "2234.68", "Recepcionista"},
        {"Heitor", 1999, 11, 19, "1582.72", "Operador"},
        {"Arthur", 1993, 3, 31, "4071.84", "Contador"},
        {"Laura", 1994, 7, 8, "3017.45", "Gerente"},
        {"Heloísa", 2003, 5, 24, "1606.85", "Eletricista"},
        {"Helena", 1996, 9, 2, "2799.93", "Gerente"}
    };

    public static void main(String[] args) {
        List<Funcionario> funcionarios = new ArrayList<>();
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        DecimalFormat df = new DecimalFormat("#,##0.00", new DecimalFormatSymbols(Locale.forLanguageTag("pt-BR")));
        // 3.1 – Inserir todos os funcionários usando loop
        for (Object[] d : dados) {
            funcionarios.add(new Funcionario(
                (String)d[0],
                LocalDate.of((int)d[1], (int)d[2], (int)d[3]),
                new BigDecimal((String)d[4]),
                (String)d[5]
            ));
        }

        // 3.2 – Remover o funcionário “João”
        funcionarios.removeIf(f -> f.getNome().equalsIgnoreCase("João"));

        // 3.3 – Imprimir todos os funcionários com todas suas informações formatadas
        System.out.println("Funcionários:");
        for (Funcionario f : funcionarios) {
            String dataFormatada = f.getDataNascimento().format(dtf);
            String salarioFormatado = df.format(f.getSalario());
            System.out.println("Nome: " + f.getNome() + ", Nascimento: " + dataFormatada + ", Salário: R$" + salarioFormatado + ", Função: " + f.getFuncao());
        }
        // 3.4 – Aumento de 10% no salário
        for (Funcionario f : funcionarios) {
            f.setSalario(f.getSalario().multiply(new BigDecimal("1.10")));
        }

        // 3.5 – Agrupar funcionários por função
        Map<String, List<Funcionario>> porFuncao = new HashMap<>();
        for (Funcionario f : funcionarios) {
            porFuncao.computeIfAbsent(f.getFuncao(), k -> new ArrayList<>()).add(f);
        }

        // 3.6 – Imprimir funcionários agrupados por função
        System.out.println("\nFuncionários agrupados por função:");
        for (String funcao : porFuncao.keySet()) {
            System.out.println("Função: " + funcao);
            for (Funcionario f : porFuncao.get(funcao)) {
                String dataFormatada = f.getDataNascimento().format(dtf);
                String salarioFormatado = df.format(f.getSalario());
                System.out.println("  Nome: " + f.getNome() + ", Nascimento: " + dataFormatada + ", Salário: R$" + salarioFormatado);
            }
        }

        // 3.8 – Funcionários que fazem aniversário nos meses 10 e 12
        System.out.println("\nFuncionários aniversariantes em outubro e dezembro:");
        for (Funcionario f : funcionarios) {
            int mes = f.getDataNascimento().getMonthValue();
            if (mes == 10 || mes == 12) {
                System.out.println("Nome: " + f.getNome() + ", Data: " + f.getDataNascimento().format(dtf));
            }
        }

        // 3.9 – Funcionário com maior idade
        Funcionario maisVelho = null;
        int maiorIdade = -1;
        LocalDate hoje = LocalDate.now();
        for (Funcionario f : funcionarios) {
            int idade = java.time.Period.between(f.getDataNascimento(), hoje).getYears();
            if (idade > maiorIdade) {
                maiorIdade = idade;
                maisVelho = f;
            }
        }
        if (maisVelho != null) {
            System.out.println("\nFuncionário com maior idade: " + maisVelho.getNome() + ", Idade: " + maiorIdade + " anos");
        }

        // 3.10 – Funcionários em ordem alfabética
        List<Funcionario> funcionariosOrdenados = new ArrayList<>(funcionarios);
        funcionariosOrdenados.sort(Comparator.comparing(Funcionario::getNome));
        System.out.println("\nFuncionários em ordem alfabética:");
        for (Funcionario f : funcionariosOrdenados) {
            System.out.println(f.getNome());
        }

        // 3.11 – Total dos salários
        BigDecimal totalSalarios = BigDecimal.ZERO;
        for (Funcionario f : funcionarios) {
            totalSalarios = totalSalarios.add(f.getSalario());
        }
        System.out.println("\nTotal dos salários: R$" + df.format(totalSalarios));

        // 3.12 – Quantos salários mínimos cada funcionário ganha
        BigDecimal salarioMinimo = new BigDecimal("1212.00");
        System.out.println("\nSalários mínimos por funcionário:");
        for (Funcionario f : funcionarios) {
            BigDecimal qtd = f.getSalario().divide(salarioMinimo, 2, java.math.RoundingMode.HALF_UP);
            System.out.println(f.getNome() + ": " + qtd + " salários mínimos");
        }
    }
}
