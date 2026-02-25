package com.sau.dti;

public class Test06 extends Test05 {

    public int dataB;

    public void ShowYai() {
        super.ShowHi();
    }

    @Override
    public void ShowHi() {
        System.out.println("Hi...Hi...Hi");
    }

    public Test06() {
        System.out.println("BBB");
    }
}

