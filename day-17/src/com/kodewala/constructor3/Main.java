package com.kodewala.constructor3;

class Animal {
    String sound = "Animal sound";

    void speak() {
        System.out.println("Animal speaks");
    }
}

class Dog extends Animal {
    String sound = "Bark";

  //  @Override
    void speak() {
        System.out.println("Dog barks");
    }

    void show() {
        System.out.println(this.sound);
        System.out.println(super.sound);

        this.speak();
        super.speak();
    }
}

public class Main {
    public static void main(String[] args) {
        Dog d = new Dog();
        d.show();
    }
}
