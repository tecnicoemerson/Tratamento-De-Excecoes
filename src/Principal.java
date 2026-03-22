import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Soma soma = new Soma();
        Subtracao subtracao = new Subtracao();
        Multiplicacao multiplicacao = new Multiplicacao();
        Divisao divisao = new Divisao();

        int opcao;
        char continuar = 's';

        System.out.println("===== CALCULADORA =====");

        do {

            try {
                // MENU COM OPÇÃO SAIR
                System.out.println("\nEscolha a operação:");
                System.out.println("1 - Soma");
                System.out.println("2 - Subtração");
                System.out.println("3 - Multiplicação");
                System.out.println("4 - Divisão");
                System.out.println("5 - Sair");

                System.out.print("Digite a opção: ");
                opcao = scanner.nextInt();

                // SE ESCOLHER SAIR
                if (opcao == 5) {
                    System.out.println("Programa encerrado pelo usuário.");
                    break;
                }

                // Entrada dos números
                System.out.print("Digite o primeiro número: ");
                double a = scanner.nextDouble();

                System.out.print("Digite o segundo número: ");
                double b = scanner.nextDouble();

                switch (opcao) {

                    case 1:
                        System.out.println("Resultado: " + soma.calcular(a, b));
                        break;

                    case 2:
                        System.out.println("Resultado: " + subtracao.calcular(a, b));
                        break;

                    case 3:
                        System.out.println("Resultado: " + multiplicacao.calcular(a, b));
                        break;

                    case 4:
                        try {
                            System.out.println("Resultado: " + divisao.calcular(a, b));
                        } catch (DivisaoPorZeroException e) {
                            System.out.println("Erro: " + e.getMessage());
                        }
                        break;

                    default:
                        System.out.println("Opção inválida!");
                }

            } catch (Exception e) {
                System.out.println("Erro: digite apenas números válidos.");
                scanner.nextLine(); // limpa entrada inválida
            }

            // PERGUNTA SE QUER CONTINUAR
            System.out.print("\nDeseja realizar outra operação? (s/n): ");
            continuar = scanner.next().charAt(0);

        } while (continuar == 's' || continuar == 'S');

        System.out.println("Programa finalizado. Obrigado!");

        scanner.close();
    }
}