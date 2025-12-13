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
public class ProGamer extends Gamer {

    private int regYears;
    private int rank;
    private final double BASE_FEE = 500;

    public ProGamer() {
    }

    public ProGamer(String id, String name, int age, int regYears, int rank) {
        super(id, name, age);
        setRegYears(regYears);
        setRank(rank);
        setCode(genCode());
        setRegistrationFee(calculateDiscount(BASE_FEE));
    }

    //constructor to be used by the GamerDA class to construct gamer objects 
    public ProGamer(String code, String id, String name, int age, int regYears, int rank, double registrationFee) {
        super(code, id, name, age, registrationFee);
        setRegYears(regYears);
        setRank(rank);
    }

    public void setRegYears(int regYears) {
        this.regYears = regYears;
    }

    public void setRank(int rank) {
        this.rank = rank;
    }

    @Override
    public String genCode() {
        String formattedRank = String.format("%02d", rank);
        String formattedAge = String.format("%02d", getAge());
        String formattedYears = String.format("%02d", regYears);
        return "P" + formattedRank + formattedAge + "-" + formattedYears;
    }

    public int getRegYears() {
        return regYears;
    }

    public int getRank() {
        return rank;
    }

    @Override
    public double calculateDiscount(double fee) {
        double discountRate = regYears * 0.05;

        if (discountRate > 0.50) {
            discountRate = 0.50;
        }

        return fee - (fee * discountRate);
    }

    NumberFormat currFormat = NumberFormat.getCurrencyInstance();

    public String toString() {
        return "Gamer-Code: " + getCode() + " \t "
                + super.toString() + " \t "
                + "Reg-Years: " + regYears + " \t "
                + "Rank " + rank + " \t "
                + "Reg-Fee: R " + String.format("%.2f", getRegitrationFee()) + "\n";
    }
}
