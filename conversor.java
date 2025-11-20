import java.util.Locale;
import java.util.Scanner;

public class ConversorTemperaturaEstiloso {

    // Funções de conversão
    public static double cParaF(double c) { return (c * 9.0/5.0) + 32.0; }
    public static double cParaK(double c) { return c + 273.15; }
    public static double fParaC(double f) { return (f - 32) * 5.0/9.0; }
    public static double kParaC(double k) { return k - 273.15; }

    // Ler inteiro com validação
    private static int lerInt(Scanner sc, String msg) {
        while (true) {
            System.out.print(msg);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (Exception e) {
                System.out.println("❌ Entrada inválida. Digite um número inteiro.");
            }
        }
    }

    // Ler double com vírgula ou ponto
    private static double lerDouble(Scanner sc, String msg) {
        while (true) {
            System.out.print(msg);
            String input = sc.nextLine().trim().replace(',', '.');
            try {
                return Double.parseDouble(input);
            } catch (Exception e) {
                System.out.println("❌ Valor inválido. Digite algo como 20,5 ou 20.5");
            }
        }
    }

    // Tela visual
    private static void telaInicial() {
        System.out.println("\n");
        System.out.println("██████████████████████████████████████");
        System.out.println("█                                    █");
        System.out.println("█     🌡️  CONVERSOR DE TEMPERATURA    █");
        System.out.println("█            (versão neon)           █");
        System.out.println("█                                    █");
        System.out.println("██████████████████████████████████████");
        System.out.println();
    }

    private static void menu() {
        System.out.println("┌──────────────────────────────────────┐");
        System.out.println("│  1 ▸ Celsius → Fahrenheit / Kelvin   │");
        System.out.println("│  2 ▸ Fahrenheit → Celsius / Kelvin   │");
        System.out.println("│  3 ▸ Kelvin → Celsius / Fahrenheit   │");
        System.out.println("│  0 ▸ Sair                            │");
        System.out.println("└──────────────────────────────────────┘");
    }

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int opcao = -1;

        while (opcao != 0) {
            telaInicial();
            menu();

            opcao = lerInt(sc, "👉 Escolha uma opção: ");

            switch (opcao) {

                case 1 -> {
                    System.out.println("\n=== Conversão: Celsius ===");
                    double c = lerDouble(sc, "Digite °C: ");
                    System.out.printf("➡ Fahrenheit: %.2f °F%n", cParaF(c));
                    System.out.printf("➡ Kelvin: %.2f K%n", cParaK(c));
                }

                case 2 -> {
                    System.out.println("\n=== Conversão: Fahrenheit ===");
                    double f = lerDouble(sc, "Digite °F: ");
                    double c = fParaC(f);
                    System.out.printf("➡ Celsius: %.2f °C%n", c);
                    System.out.printf("➡ Kelvin: %.2f K%n", cParaK(c));
                }

                case 3 -> {
                    System.out.println("\n=== Conversão: Kelvin ===");
                    double k = lerDouble(sc, "Digite K: ");
                    if (k < 0) {
                        System.out.println("❌ Kelvin não pode ser negativo!");
                        break;
                    }
                    double c = kParaC(k);
                    System.out.printf("➡ Celsius: %.2f °C%n", c);
                    System.out.printf("➡ Fahrenheit: %.2f °F%n", cParaF(c));
                }

                case 0 -> System.out.println("\nEncerrando... 🔚");

                default -> System.out.println("❌ Opção inválida!");
            }

            // Pausa estética
            if (opcao != 0) {
                System.out.println("\nPressione ENTER para continuar...");
                sc.nextLine();
            }
        }

        sc.close();
    }
}
z