package com.polymorphism;

public class Main {
	public static void main(String[] args) {
		
	Animal animal = new Animal();
    Animal d = new Dog();
    Animal c = new Cat();
    Animal l = new Lion();

    animal.sound();
    d.sound();
    c.sound();
    l.sound();

  }
}