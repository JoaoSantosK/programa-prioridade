import java.util.*;
import java.util.Scanner;

class Familia {
    int id;
    double rendaPerCapita;
    int dependentes;
    boolean possuiDeficiencia;
    int tempoSemEmprego;
    boolean bairroRisco;

    double pontuacao;
    String explicacao;
    String faixa;

        public Familia(int id, double rendaPerCapita, int dependentes, boolean possuiDeficiencia, int tempoSemEmprego, boolean bairroRisco) {
            this.id = id;
            this.rendaPerCapita = rendaPerCapita;
            this.dependentes = dependentes;
            this.possuiDeficiencia = possuiDeficiencia;
            this.tempoSemEmprego = tempoSemEmprego;
            this.bairroRisco = bairroRisco;
        }
}

public class Main {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        List<Familia> familias = new ArrayList<>();

        System.out.println("Quantas famílias deseja cadastrar? ");
        int qtd = leitor.nextInt();

        for (int i = 0; i < qtd; i++) {
            System.out.println("Família " + i + " ---");

            System.out.print("ID: ");
            int id = leitor.nextInt();

            System.out.print("Renda: ");
            double renda = leitor.nextDouble();

            System.out.print("Número de dependentes: ");
            int dependentes = leitor.nextInt();

            System.out.print("Possui deficiência? (true/false): ");
            boolean deficiencia = leitor.nextBoolean();

            System.out.print("Tempo desempregado (meses): ");
            int desemprego = leitor.nextInt();

            System.out.print("Bairro de risco? (true/false): ");
            boolean risco = leitor.nextBoolean();

            Familia f = new Familia(id, renda, dependentes, deficiencia, desemprego, risco);

            validarDados(f);
            calcularPontuacao(f);
            definirFaixa(f);

            familias.add(f);
        }

        // Ordena por prioridade
        familias.sort((a, b) -> Double.compare(b.pontuacao, a.pontuacao));

        for (Familia f : familias) {
            System.out.println("\nFamília ID: " + f.id);
            System.out.println("Pontuação: " + f.pontuacao);
            System.out.println("Faixa: " + f.faixa);
            System.out.println("Explicação: " + f.explicacao);
        }

    }

    // Validação
    public static void validarDados (Familia f) {
        if (f.rendaPerCapita < 0) {
            throw new IllegalArgumentException("Renda não pode ser negativa");
        }
        if (f.dependentes < 0) {
            throw new IllegalArgumentException("Dependentes não pode ser negativo");
        }
    }

    public static void calcularPontuacao(Familia f) {
        double pontos = 0;
        StringBuilder explicacao =  new StringBuilder();

        // Renda
        if (f.rendaPerCapita < 500) {
            pontos += 30;
            explicacao.append("+30 Renda muito baixa; ");
        } else if (f.rendaPerCapita < 1000) {
            pontos += 20;
            explicacao.append("+20 Renda baixa; ");
        } else {
            pontos += 5;
            explicacao.append("+5 Renda mais alta; ");
        }

        // Dependentes
        pontos += f.dependentes * 5;
        explicacao.append("+" + (f.dependentes) + " dependentes; ");

        // Deficiencia
        if (f.possuiDeficiencia) {
            pontos += 15;
            explicacao.append("+15 Deficiência; ");
        }

        // Bairro risco
        if (f.bairroRisco) {
            pontos += 10;
            explicacao.append("+10 Bairro de risco; ");
        }

        f.pontuacao = pontos;
        f.explicacao = explicacao.toString();
    }

    public static void definirFaixa(Familia f) {
        if (f.pontuacao >= 70) {
            f.faixa = "ALTA PRIORIDADE";
        } else if (f.pontuacao >= 40) {
            f.faixa = "MÉDIA PRIORIDADE";
        } else if (f.pontuacao < 40){
            f.faixa = "BAIXA PRIORIDADE";
        } else {
            f.faixa = "REVISÃO NECESSÁRIA";
        }
    }

}