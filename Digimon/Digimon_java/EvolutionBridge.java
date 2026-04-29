import java.util.List;

public class EvolutionBridge {

    public static void main(String[] args) {
        if (args.length < 7) {
            System.err.println("Usage: java EvolutionBridge <name> <level> <hp> <speed> <atk> <peso> <erros>");
            System.exit(1);
        }

        try {
            String nome = args[0];
            String nivel = args[1];
            int hp = Integer.parseInt(args[2]);
            int speed = Integer.parseInt(args[3]);
            int atk = Integer.parseInt(args[4]);
            int peso = Integer.parseInt(args[5]);
            int erros = Integer.parseInt(args[6]);

            Digimon atual = new Digimon(nome, nivel, hp, speed, atk, peso, erros);
            List<Digimon> lista = getProximaFase(nivel);

            if (lista == null) {
                System.out.println("{\"error\": \"Max level reached\"}");
                return;
            }

            // Simple rules for min/max based on current level (same as in Main.java)
            int min = 0, max = 0;
            switch (nivel) {
                case "Baby":      min = 1;  max = 5;  break;
                case "Training":  min = 5;  max = 10; break;
                case "Rookie":    min = 10; max = 20; break;
                case "Champion":  min = 20; max = 40; break;
            }

            // For the bridge, we assume the user already added the attributes in PHP
            // But if we want to follow the same logic as Main.java, we might need to handle it.
            // Actually, in the PHP app, the user trains first, then clicks evolve.
            // Let's just perform the evolution calculation based on current status.

            // Rule Numemon (from Evolucao.java)
            if (atual.erros >= 10) {
                atual.nome = "Numemon";
                atual.nivel = "Rookie";
            } else {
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
                if (melhor != null) {
                    atual.nome = melhor.nome;
                    atual.nivel = melhor.nivel;
                }
            }

            // Output JSON
            System.out.printf("{\"nome\":\"%s\", \"nivel\":\"%s\", \"hp\":%d, \"speed\":%d, \"atk\":%d, \"peso\":%d, \"erros\":%d}\n",
                    atual.nome, atual.nivel, atual.hp, atual.speed, atual.atk, atual.peso, atual.erros);

        } catch (Exception e) {
            System.out.println("{\"error\": \"" + e.getMessage() + "\"}");
        }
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
