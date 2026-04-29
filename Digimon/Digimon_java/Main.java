import java.util.Scanner;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Digimon atual = new Digimon("Botamon", "Baby", 5, 2, 2, 10, 0);
        String nivelAtual = "Baby";

        int opcao;

        do {
            System.out.println("\n=== MENU DIGIMON ===");
            System.out.println("1 - Ver status");
            System.out.println("2 - Evoluir");
            System.out.println("0 - Sair");

            opcao = sc.nextInt();

            switch (opcao) {

                case 1:
                    atual.mostrarStatus();
                    break;

                case 2:
                    List<Digimon> lista = getProximaFase(nivelAtual);

                    if (lista == null) {
                        System.out.println("Já está no nível máximo!");
                        break;
                    }

                    int min = 0, max = 0;

                    switch (nivelAtual) {
                        case "Baby":      min = 1;  max = 5;  break;
                        case "Training":  min = 5;  max = 10; break;
                        case "Rookie":    min = 10; max = 20; break;
                        case "Champion":  min = 20; max = 40; break;
                    }

                    atual = Evolucao.evoluir(atual, lista, sc, min, max);
                    nivelAtual = atual.nivel;

                    System.out.println("\n🔥 Evoluiu para: " + atual.nome);
                    break;

                case 0:
                    System.out.println("Saindo...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        sc.close();
    }

    public static List<Digimon> getProximaFase(String nivelAtual) {
        switch (nivelAtual) {
            case "Baby": return ListaDigimons.training;
            case "Training": return ListaDigimons.rookie;
            case "Rookie": return ListaDigimons.champion;
            case "Champion": return ListaDigimons.ultimate;
            default: return null;
        }
    }
}