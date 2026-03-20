import java.util.Scanner;

public class Jogador extends Criatura {

    private Arma[] armas = {
            new Faca(),
            new Pistola(),
            new Espada(),
            new ArcoEFlecha(),
            new Metralhadora(),
            new Machado()
    };

    public Jogador(String nome) {
        super(nome, 1000);
    }

    @Override
    public void fazAtaque(Criatura alvo) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Escolha sua arma: ");

        int n = 0;
        for(Arma arma : armas) {
            n++;
            System.out.println(n + ")");
            arma.descricao();
        }

        int escolha = sc.nextInt();
        while (escolha < 1 || escolha > n) {
            System.out.println("Número inválido, digite novamente");
            escolha = sc.nextInt();
        }

        armas[escolha - 1].acao(alvo);
    }

    @Override
    public void fraseApresentacao() {
        System.out.println("Nathan: Não contava com a minha astúcia");
    }

    @Override
    public void fraseMorte() {
        System.out.println("Nathan: Eu voltarei pra te derrotar");
    }
}
