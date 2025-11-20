import java.util.InputMismatchException;
import java.util.Scanner;

public class SistemaEscolarNeon {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            limparTela();
            cabecalho();

            System.out.println("┌────────────────────────────┐");
            System.out.println("│ 1 ▸ Cadastrar notas        │");
            System.out.println("│ 2 ▸ Sair                   │");
            System.out.println("└────────────────────────────┘");
            System.out.print("👉 Escolha uma opção: ");

            int opcao = lerInt(scanner);

            if (opcao == 1) {
                calcularNotas(scanner);
            } else if (opcao == 2) {
                System.out.println("\nEncerrando... Até logo! 👋");
                break;
            } else {
                System.out.println("❌ Opção inválida!");
                pausar(scanner);
            }
        }

        scanner.close();
    }

    // --------------------------------------------
    //               INTERFACE
    // --------------------------------------------

    private static void cabecalho() {
        System.out.println("█████████████████████████████████");
        System.out.println("█                               █");
        System.out.println("█     🎓 SISTEMA ESCOLAR 3.0     █");
        System.out.println("█            (NEON)             █");
        System.out.println("█                               █");
        System.out.println("█████████████████████████████████\n");
    }

    private static void limparTela() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    private static void pausar(Scanner sc) {
        System.out.println("\nPressione ENTER para continuar...");
        sc.nextLine();
    }

    // --------------------------------------------
    //          FUNÇÃO PRINCIPAL DO BOLETIM
    // --------------------------------------------

    public static void calcularNotas(Scanner scanner) {
        limparTela();
        cabecalho();

        System.out.print("👤 Nome do aluno: ");
        String nome = scanner.nextLine();

        double[] notas = new double[8];
        double[] bimestres = new double[4];
        double[] semestres = new double[2];

        // Entrada das notas
        for (int i = 0; i < notas.length; i++) {
            notas[i] = lerNota(scanner, i + 1);
        }

        // Bimestres
        for (int i = 0; i < 4; i++) {
            bimestres[i] = (notas[i * 2] + notas[i * 2 + 1]) / 2.0;
        }

        // Semestres
        for (int i = 0; i < 2; i++) {
            semestres[i] = (bimestres[i * 2] + bimestres[i * 2 + 1]) / 2.0;
        }

        double mediaFinal = (semestres[0] + semestres[1]) / 2.0;

        String situacao;
        if (mediaFinal >= 7) situacao = "APROVADO ✅";
        else if (mediaFinal >= 5) situacao = "RECUPERAÇÃO ⚠";
        else situacao = "REPROVADO ❌";

        // --------------------------------------------
        //              EXIBIÇÃO DO BOLETIM
        // --------------------------------------------

        limparTela();
        cabecalho();

        System.out.println("📄 BOLETIM FINAL");
        System.out.println("------------------------------");
        System.out.println("Aluno: " + nome + "\n");

        for (int i = 0; i < 4; i++) {
            System.out.printf("%dº Bimestre: %.2f%n", i + 1, bimestres[i]);
        }
        System.out.println();

        for (int i = 0; i < 2; i++) {
            System.out.printf("%dº Semestre: %.2f%n", i + 1, semestres[i]);
        }

        System.out.println("\n------------------------------");
        System.out.printf("📌 Média Final: %.2f%n", mediaFinal);
        System.out.println("📍 Situação: " + situacao);
        System.out.println("------------------------------");

        pausar(scanner);
    }

    // --------------------------------------------
    //               VALIDAÇÕES
    // --------------------------------------------

    public static int lerInt(Scanner sc) {
        while (true) {
            try {
                int num = sc.nextInt();
                sc.nextLine();
                return num;
            } catch (Exception e) {
                System.out.println("❌ Entrada inválida! Digite um número.");
                sc.nextLine();
                System.out.print("👉 Digite novamente: ");
            }
        }
    }

    public static double lerNota(Scanner scanner, int numero) {
        while (true) {
            try {
                System.out.print("Digite a nota " + numero + " (0 a 10): ");
                double nota = scanner.nextDouble();

                if (nota >= 0 && nota <= 10) {
                    return nota;
                } else {
                    System.out.println("❌ Nota inválida. Deve ser entre 0 e 10.");
                }
            } catch (InputMismatchException e) {
                System.out.println("❌ Entrada inválida! Use números decimais (ex: 8.5).");
                scanner.next();
            }
        }
    }
}
