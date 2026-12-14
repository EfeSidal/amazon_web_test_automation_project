package com.test;

public class product {
    String name;
    String price;

    void printInfo() {
        System.out.println(name + "-" + price + "TL");
    }

    public static void main(String[] args) {
        product urun1 = new product();
        urun1.name = "kalem";
        urun1.price = "1";
        product urun2 = new product();
        urun2.name = "kitap";
        urun2.price = "5";
        urun1.printInfo();
        urun2.printInfo();
    }
}
