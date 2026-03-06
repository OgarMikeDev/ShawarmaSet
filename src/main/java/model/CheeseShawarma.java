package model;

public class CheeseShawarma extends Shawarma {
    public CheeseShawarma(int price, int countMeet, MainIngredient mainIngredient, String surnameCustomer) {
        super(price, countMeet, mainIngredient, surnameCustomer);
    }

    @Override
    public void descriptionShawarma() {
        System.out.println("Если жизнь у вас лафа, кушай сырный шаурма");
    }
}
