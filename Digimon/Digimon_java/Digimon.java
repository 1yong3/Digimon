public class Digimon {

    String nome;
    String nivel;

    int hp;
    int speed;
    int atk;
    int peso;
    int erros;

    public Digimon(String nome, String nivel, int hp, int speed, int atk, int peso, int erros) {
        this.nome = nome;
        this.nivel = nivel;
        this.hp = hp;
        this.speed = speed;
        this.atk = atk;
        this.peso = peso;
        this.erros = erros;
    }

    public void somarAtributos(int hp, int speed, int atk, int peso, int erros) {
        this.hp += hp;
        this.speed += speed;
        this.atk += atk;
        this.peso += peso;
        this.erros += erros;
    }

    public int calcularDistancia(int hp, int speed, int atk, int peso, int erros) {
        return Math.abs(this.hp - hp)
                + Math.abs(this.speed - speed)
                + Math.abs(this.atk - atk)
                + Math.abs(this.peso - peso)
                + Math.abs(this.erros - erros);
    }

    public void mostrarStatus() {
        System.out.println("\n=== STATUS ===");
        System.out.println("Nome: " + nome);
        System.out.println("Nivel: " + nivel);
        System.out.println("HP: " + hp);
        System.out.println("Speed: " + speed);
        System.out.println("ATK: " + atk);
        System.out.println("Peso: " + peso);
        System.out.println("Erros: " + erros);
    }
}