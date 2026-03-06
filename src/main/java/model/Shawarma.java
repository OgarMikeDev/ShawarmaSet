package model;

import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;

public abstract class Shawarma implements Comparable<Shawarma> {
    private Integer price;
    private int countMeet; //gr
    private MainIngredient mainIngredient;
    private String surnameCustomer;
    //TODO Сортировка шаурмы по цене
    private static Set<Shawarma> shawarmaSet = new TreeSet<>();

    public abstract void descriptionShawarma();

    public Shawarma(int price, int countMeet, MainIngredient mainIngredient, String surnameCustomer) {
        this.price = price;
        this.countMeet = countMeet;
        this.mainIngredient = mainIngredient;
        this.surnameCustomer = surnameCustomer;
        shawarmaSet.add(this);
    }

    @Override
    public int compareTo(Shawarma o) {
        return this.price.compareTo(o.price);
    }

    public static void printSetShawarma() {
        System.out.println(shawarmaSet);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Shawarma shawarma = (Shawarma) o;
        return price == shawarma.price && countMeet == shawarma.countMeet && mainIngredient == shawarma.mainIngredient;
    }

    @Override
    public int hashCode() {
        return Objects.hash(price, countMeet, mainIngredient);
    }

    @Override
    public String toString() {
        return "Shawarma{" +
                "price=" + price +
                ", countMeet=" + countMeet +
                ", mainIngredient=" + mainIngredient +
                ", surnameCustomer='" + surnameCustomer + '\'' +
                '}';
    }
}
