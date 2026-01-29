package com.coforge.consturctor;

public class parameterized_constructor {
	
	public parameterized_constructor(int a,int b) {     //constructor 1
		int c=a+b;
		System.out.println("Summation is :  "+ c);
	}
	public parameterized_constructor(double a,double b) {     //constructor 2
		double c=a+b;
		System.out.println("Summation is :  "+ c);
	}
	
	public void display() {
		System.out.println("Constructor overloading is working successfully ");
	}

	public static void main(String[] args) {
		parameterized_constructor obj1= new parameterized_constructor(10,20);
		obj1.display();
		parameterized_constructor obj2 = new parameterized_constructor(20.55,22.55);
		obj2.display();
	}

}
