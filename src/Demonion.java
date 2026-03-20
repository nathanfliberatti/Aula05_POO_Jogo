public class Demonion extends Inimigo{


    public Demonion() {
        super("Demonion", 500, 200, new Escudo(10));
    }

    @Override
    public void fraseApresentacao() {
        System.out.println("Demonion: Eu sou o Demonion");
    }

    @Override
    public void fraseMorte() {
        System.out.println("Demonion: Eu voltarei para me vingar");
    }
}
