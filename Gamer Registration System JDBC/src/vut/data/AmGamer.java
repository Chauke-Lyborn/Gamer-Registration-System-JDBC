/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package vut.data;

import java.text.NumberFormat;

/**
 *
 * @author Examiner
 */
public class AmGamer extends Gamer {

    private int category;
    private final double BASE_FEE = 250;

    public AmGamer() {
    }

    public AmGamer(String id, String name, int age, int category) {
        super(id, name, age);
        setCategory(category);
        setCode(genCode());
        setRegistrationFee(calculateDiscount(BASE_FEE));
    }

    public AmGamer(String code, String id, String name, int age, int category, double registrationFee) {
        super(code, id, name, age, registrationFee);
        setCategory(category);
    }

    public void setCategory(int category) {
        this.category = category;
    }

    public int getCategory() {
        return category;
    }

    @Override
    public String genCode() {

        return 'A' + getId() + "-" + getCategory();
    }

    @Override
    public double calculateDiscount(double fee) {
        double discountRate = 0;
        if (category == 1) {
            if (getAge() < 16) {
                discountRate = 0.40;
            } else if (getAge() >= 16) {
                discountRate = 0.30;
            }
        } else if (category == 2) {
            discountRate = 0.20;
        }

        return fee - (fee * discountRate);
    }

    NumberFormat currFormat = NumberFormat.getCurrencyInstance();

    @Override
    public String toString() {
        return "Gamer-Code: " + getCode() + " \t "
                + super.toString() + " \t "
                + "Category: " + category + " \t "
                + "Reg-Fee: R " + String.format("%.2f", getRegitrationFee()) + "\n";
    }

}
