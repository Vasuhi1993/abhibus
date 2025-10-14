package org.bik;

public class Ktm implements Bike{
	public void cost() {
		System.out.println("bike cost is 60k");
	}
	public void speed() {
		System.out.println("Speed of the bikeis 60km/ltr");

	}
	public static void main(String[] args) {
		Ktm k=new Ktm();
		k.cost();
		k.speed();
	}

}
