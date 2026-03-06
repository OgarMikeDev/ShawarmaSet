import model.*;

public class Main {
    public static void main(String[] args) {
        Shawarma shawarma1 = new CheeseShawarma(410, 100, MainIngredient.СЫР, "Армен-джян");
        shawarma1.descriptionShawarma();
        Shawarma shawarma2 = new HotShawarma(370, 80, MainIngredient.ХАЛАПЕНЬ, "Котлета-джян");
        shawarma2.descriptionShawarma();
        Shawarma shawarma3 = new CheeseShawarma(410, 100, MainIngredient.СЫР, "Армен-джян");
        Shawarma shawarma4 = new BarbecueShawarma(360, 150, MainIngredient.СОУС_БАРБЕКЮ, "Просто Коля");
        shawarma4.descriptionShawarma();

        Shawarma.printSetShawarma();
    }
}
