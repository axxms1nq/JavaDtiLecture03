package com.sau.dti;

public class Test03 {
    public String fullname;
    public int age = 999;

    public void showData() {
        System.out.println("Your name is" + fullname);
        System.out.println("Your age is" + age);
    }
    public void showData(String info){
        System.out.println(info);
    }

    public Test03(String fullname, int age) {
        this.fullname = fullname;
        this.age = age;
    }

    public Test03() {
        System.out.println("Hello....");
    }
}