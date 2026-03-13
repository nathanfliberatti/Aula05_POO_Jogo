public class Malignus extends Inimigo{


    public Malignus() {
        super("Malignus", 1000, 50);
    }

    @Override
    public void fraseApresentacao() {
        System.out.println("Vou te matar!");
    }

    @Override
    public void fraseMorte() {
        System.out.println("Eu voltarei para me vingar!");
    }
}

