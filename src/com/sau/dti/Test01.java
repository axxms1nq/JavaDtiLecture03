package com.sau.dti;

public class Test01 {
    //Data member
    public int data_1;
    public String data_2;

    public void showHi() {
        System.out.println("Hi.....");
    }

    public void ShowHi(String info) {
        System.out.println("Hi..." + info);
    }

    public void ShowHi(int number) {
        System.out.println("Hi...." + number);
    }

    public double sumNumber(double n1, double n2) {
        return n1 + n2;
    }
}
