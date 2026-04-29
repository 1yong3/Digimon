import java.util.List;
import java.util.Scanner;

public class Evolucao {

    public static Digimon evoluir(Digimon atual, List<Digimon> lista, Scanner sc, int min, int max) {

        System.out.println("\nDigite os atributos (" + min + " até " + max + "):");

        System.out.print("HP: ");
        int hp = limitar(sc.nextInt(), min, max);

        System.out.print("Speed: ");
        int speed = limitar(sc.nextInt(), min, max);

        System.out.print("ATK: ");
        int atk = limitar(sc.nextInt(), min, max);

        System.out.print("Peso: ");
        int peso = limitar(sc.nextInt(), min, max);

        System.out.print("Erros: ");
        int erros = limitar(sc.nextInt(), 0, 10);

        atual.somarAtributos(hp, speed, atk, peso, erros);

        // Regra Numemon
        if (atual.erros >= 10) {
            atual.nome = "Numemon";
            atual.nivel = "Rookie";
            return atual;
        }

        Digimon melhor = null;
        int menorDist = Integer.MAX_VALUE;

        for (Digimon d : lista) {
            int dist = d.calcularDistancia(
                atual.hp, atual.speed, atual.atk, atual.peso, atual.erros
            );

            if (dist < menorDist) {
                menorDist = dist;
                melhor = d;
            }
        }

        atual.nome = melhor.nome;
        atual.nivel = melhor.nivel;

        return atual;
    }

    private static int limitar(int valor, int min, int max) {
        if (valor < min) return min;
        if (valor > max) return max;
        return valor;
    }
}