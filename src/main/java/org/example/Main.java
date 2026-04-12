import java.util.Scanner;

class Main {
    public static void main(String[] args) {

        while (true) {

            System.out.println("\n===========================");
            System.out.println("--- CALCULADORA CUBAGEM ---");
            System.out.println("===========================");
            System.out.println("Digite as dimensões do objeto (comprimento, largura e altura): ");

            Scanner input = new Scanner(System.in);

            System.out.print("Comprimento: ");
            double comprimento = input.nextDouble();

            System.out.print("Largura: ");
            double largura = input.nextDouble();

            System.out.print("altura: ");
            double altura = input.nextDouble();

            while (true) {
                if (comprimento <= 0 || largura <= 0 || altura <= 0) {
                    System.out.println("Dimensões inválidas! Por favor, insira valores positivos.");

                    System.out.print("Comprimento: ");
                    comprimento = input.nextDouble();

                    System.out.print("Largura: ");
                    largura = input.nextDouble();

                    System.out.print("Altura: ");
                    altura = input.nextDouble();
                }
                else {
                    System.out.println("Dimensões válidas! Prosseguindo para a escolha do modal...");
                    break;
                }
            }

            System.out.println("Qual o modal: ");
            System.out.println("1 - Rodoviario (300 kg)");
            System.out.println("2 - Aerio (166,66 kg)");
            System.out.println("3 - Maritimo (1000 kg)");

            double result = 0;
            boolean escolhaValida = false;

            while (!escolhaValida) {
                int escolhaModal = input.nextInt();

                if (escolhaModal == 1) {
                    result = (comprimento * largura * altura) * 300;
                    escolhaValida = true;
                }
                else if (escolhaModal == 2) {
                    result = (comprimento * largura * altura) * 166.66;
                    escolhaValida = true;
                }
                else if (escolhaModal == 3) {
                    result = (comprimento * largura * altura) * 1000;
                    escolhaValida = true;
                }
                else {
                    System.out.println("Opcao incorreta! Tente novamente.");
                    System.out.print("Escolha uma opcao (1, 2 ou 3): ");
                }
            }

            System.out.println("Resultado final em kg: " + result + " kg");
            System.out.println("-----------------------------------");

            System.out.println("Deseja calcular outra cubagem? (s/n)");
            String resposta = input.next();

            if (resposta.equalsIgnoreCase("n")) {
                System.out.println("Encerrando a calculadora de cubagem. Obrigado!");
                break;
            }
        }
    }

}
