package com.sau.dti;

public class MainTest03 {
    public  static  void main(){
        Test03 x1 = new Test03();
        Test03 x2 = new Test03("Sombat", 25);
        Test03 x3 = new Test03("Somsri", 19);

        x1.age = 30;
        x3.age = x1.age;

        System.out.println(x1.age);
        System.out.println(x2.age);
        System.out.println(x3.age);

        x1.fullname = x2.fullname;
        x2.fullname = "Somjai";

        x2.showData();
        x1.showData("wow.wow.wow");
    }
}
