package model;

public class BarbecueShawarma extends Shawarma {
    public BarbecueShawarma(int price, int countMeet, MainIngredient mainIngredient, String surnameCustomer) {
        super(price, countMeet, mainIngredient, surnameCustomer);
    }

    @Override
    public void descriptionShawarma() {
        System.out.println("Покупай брат барбекю шаурма со свининой ещё чё-то там");
    }
}
