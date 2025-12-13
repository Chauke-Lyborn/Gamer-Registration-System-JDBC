/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package vut.data;

import java.util.ArrayList;

/**
 *
 * @author examiner
 */
public abstract class Gamer {

    private String id, name, code;
    private int age;
    protected double registrationFee;

    public Gamer() {
    }
//constructor used by the GUI to create gamer objects

    public Gamer(String id, String name, int age) {
        setId(id);
        setName(name);
        setAge(age);
    }

    //constructor to be used by the GamerDA class to construct gamer objects
    public Gamer(String code, String id, String name, int age, double registrationFee) {
        setCode(code);
        setId(id);
        setName(name);
        setAge(age);
        setRegistrationFee(registrationFee);

    }

    public double getRegitrationFee() {
        return registrationFee;
    }

    public void setRegistrationFee(double registrationFee) {
        
        this.registrationFee = registrationFee;
    }

    private void setId(String id) {
        this.id = id;
    }

    private void setName(String name) {
        this.name = name;
    }

    private void setAge(int age) {
        this.age = age;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getCode() {
        return code;
    }

    public abstract double calculateDiscount(double fee);

    public abstract String genCode();

    
 @Override
public String toString() {
    return "ID: " + id + " \t Name: " + name + " \t Age: " + age;
}

   

  public  void initialiseConnection() throws DataStorageException {
        GamerDA.initialiseConnection();
    }

    public  void addNewGamer(Gamer objGamer) throws DuplicateException {
        GamerDA.addNewGamer(objGamer);
    }

    public  ArrayList<Gamer> returnAllGamers() throws NotFoundException {
        return GamerDA.returnAllGamers();
    }

    public  double calcAverageAge() throws NotFoundException {
        return GamerDA.calcAverageAge();
    }

    public  void updateCategory(String code, int category) throws NotFoundException {
        GamerDA.updateCategory(code, category);
    }
}
