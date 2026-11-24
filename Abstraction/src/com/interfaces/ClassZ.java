package com.interfaces;

public class ClassZ implements I5, I4 {

	@Override
	public void m1() {
		System.out.println("Implemented m1 method");

	}

	@Override
	public void m2() {
		System.out.println("Implemented m2 method");

	}

	@Override
	public void show() {
		System.out.println("Implemented show method");

	}

	public static void main(String[] args) {

		I4 i4 = new ClassZ();
		I5 i5 = new ClassZ();
		i4.m1();
		i4.show();
		i5.m2();
		i5.show();

	}

}
