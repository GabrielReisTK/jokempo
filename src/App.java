public class App {
    public static void main(String[] args) throws Exception {
        try (java.util.Scanner sc = new java.util.Scanner(System.in)) {
            boolean continuarJogando = true;
            
            while (continuarJogando) {
            System.out.println("\nBem vindo ao Jokempô!");
            System.out.println("Escolha uma das opções abaixo:");
            System.out.println("1 - Pedra");
            System.out.println("2 - Papel");
            System.out.println("3 - Tesoura");
            System.out.println("0 - Sair do jogo");

            int escolhaDoUsuario = sc.nextInt();
            
            if (escolhaDoUsuario == 0) {
                continuarJogando = false;
                System.out.println("Obrigado por jogar!");
                continue;
            }

            int escolhaDoComputador = new java.util.Random().nextInt(3) + 1;

            switch (escolhaDoUsuario) {
                case 1 -> System.out.println("Você escolheu Pedra.");
                case 2 -> System.out.println("Você escolheu Papel.");
                case 3 -> System.out.println("Você escolheu Tesoura.");
                default -> {
                System.out.println("Opção inválida. Por favor, escolha 1, 2 ou 3.");
                continue;
                }
            }

            switch (escolhaDoComputador) {
                case 1 -> System.out.println("O computador escolheu Pedra.");
                case 2 -> System.out.println("O computador escolheu Papel.");
                case 3 -> System.out.println("O computador escolheu Tesoura.");
            }

            if (escolhaDoUsuario == escolhaDoComputador) {
                System.out.println("Empate!");
            } else if ((escolhaDoUsuario == 1 && escolhaDoComputador == 3) ||
                (escolhaDoUsuario == 2 && escolhaDoComputador == 1) ||
                (escolhaDoUsuario == 3 && escolhaDoComputador == 2)) {
                System.out.println("Você venceu!");
            } else {
                System.out.println("O computador venceu!");
            }
            }
        }
}
}