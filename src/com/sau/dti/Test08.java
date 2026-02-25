package com.sau.dti;

public class Test08 extends Test06 {
    public int dataC;

    public Test08() {
        System.out.println("CCC");
    }

    @Override
    public void ShowHi() {
        System.out.println("Hello");
    }

    public void ShowHiMae() {
        super.ShowHi();
    }

    public void ShowHiYai() {
        super.ShowYai();
    }
}
