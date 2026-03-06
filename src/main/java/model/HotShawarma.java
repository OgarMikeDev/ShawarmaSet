package model;

public class HotShawarma extends Shawarma {
    public HotShawarma(int price, int countMeet, MainIngredient mainIngredient, String surnameCustomer) {
        super(price, countMeet, mainIngredient, surnameCustomer);
    }

    @Override
    public void descriptionShawarma() {
        System.out.println("Мистер шаурмэк приготовит чебурек(шутка, это будет острая шаурма)");
    }
}
