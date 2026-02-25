package com.sau.dti;

public class Test02 {
    public int dataA = 10;
    public int dataB;

    public void showDataAB() {
        System.out.println(dataA);
        System.out.println(dataB);
    }

    public Test02() {
        System.out.println("Wow.....");
    }

    public Test02(int dataB) {
        this.dataB = dataB;
    }
}
