import java.util.Scanner;
import java.util.Random;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int vidasRestantes = 6;
        String letrasCertas = "";
        String letrasTentadas = "";
        char letraChutada;
        String palavra = sortearPalavra();
        boolean ganhou = false;

        do {
            limparTela();
            logo();
            System.out.print("\nVidas restantes: " + vidasRestantes);
            System.out.print("\nLetras tentadas: " + letrasTentadas + "\n");
            exibiForca(vidasRestantes);
            exibiPalavraTela(palavra, letrasCertas);
            System.out.println();

            while (true) {
                System.out.println("Digite uma letra: ");
                String entrada = sc.next().toLowerCase();

                if (entrada.length() != 1 || !Character.isLetter(entrada.charAt(0))) {
                    System.out.println("Digite apenas uma letra!");
                    continue;
                }

                letraChutada = entrada.charAt(0);

                if (letrasTentadas.contains(Character.toString(letraChutada))) {
                    System.out.println("Você já digitou essa letra!");
                    continue;
                } else {
                    break;
                }
            }

            letrasTentadas += letraChutada;

            if (acertouLetra(palavra, letraChutada)) {
                letrasCertas += letraChutada;
            } else {
                vidasRestantes--;
            }

            if (palavraCompleta(palavra, letrasCertas)) {
                limparTela();
                exibiForca(vidasRestantes);
                exibiPalavraTela(palavra, letrasCertas);
                ganhou = true;
                break;
            }

        } while (vidasRestantes > 0);

        System.out.println("\n======================================");

        if (ganhou) {
            System.out.println("PARABÉNS! Você ganhou!");
        } else {
            System.out.println("Você perdeu!");
            System.out.println("A palavra era: " + palavra + "\n");
            exibiForca(0);
        }
    }

    static void logo() {
        System.out.println("""
           
                ██╗ ██████╗  ██████╗  ██████╗
                ██║██╔═══██╗██╔════╝ ██╔═══██╗
                ██║██║   ██║██║  ███╗██║   ██║
           ██   ██║██║   ██║██║   ██║██║   ██║
           ╚█████╔╝╚██████╔╝╚██████╔╝╚██████╔╝
            ╚════╝  ╚═════╝  ╚═════╝  ╚═════╝

                     J O G O   D A
                       F O R C A
           
           """);
    }

    static String sortearPalavra() {
        String[] palavras = {
                "banana", "computador", "programacao", "java", "teclado",
                "monitor", "mouse", "celular", "internet", "jogos",
                "livro", "caderno", "caneta", "mesa", "cadeira",
                "escola", "professor", "amizade", "aventura", "musica"
        };
        Random random = new Random();
        int indece = random.nextInt(palavras.length);
        return palavras[indece];
    }

    static boolean acertouLetra(String palavra, char letraChutada) {
        return palavra.contains(Character.toString(letraChutada));
    }

    static void exibiPalavraTela(String palavraSecreta, String letrasCertas) {
        System.out.println();
        for (int i = 0; i < palavraSecreta.length(); i++) {
            char letra = palavraSecreta.charAt(i);
            if (letrasCertas.contains(Character.toString(letra))) {
                System.out.print(" " + letra + " ");
            } else {
                System.out.print(" _ ");
            }
        }
        System.out.println();
    }

    static boolean palavraCompleta(String palavra, String letrasCertas) {
        for (int i = 0; i < palavra.length(); i++) {
            char letra = palavra.charAt(i);
            if (!letrasCertas.contains(Character.toString(letra))) {
                return false;
            }
        }
        return true;
    }

    static void limparTela() {
        try {
            if (System.getProperty("os.name").contains("Windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                new ProcessBuilder("clear").inheritIO().start().waitFor();
            }
        } catch (Exception e) {
            System.out.println("Erro ao limpar a tela");
        }
    }

    static void exibiForca(int contagemErro) {
        switch (contagemErro) {
            case 6 -> System.out.println("""
                    +---+
                    |   |
                    |
                    |
                    |
                    |
                    =========""");
            case 5 -> System.out.println("""
                    +---+
                    |   |
                    |   O
                    |
                    |
                    |
                    =========""");
            case 4 -> System.out.println("""
                    +---+
                    |   |
                    |   O
                    |   |
                    |
                    |
                    =========""");
            case 3 -> System.out.println("""
                    +---+
                    |   |
                    |   O
                    |  /|
                    |
                    |
                    =========""");
            case 2 -> System.out.println("""
                    +---+
                    |   |
                    |   O
                    |  /|\\
                    |
                    |
                    =========""");
            case 1 -> System.out.println("""
                    +---+
                    |   |
                    |   O
                    |  /|\\
                    |  /
                    |
                    =========""");
            case 0 -> System.out.println("""
                    +---+
                    |   |
                    |   O
                    |  /|\\
                    |  / \\
                    |
                    =========""");
        }
    }
}
