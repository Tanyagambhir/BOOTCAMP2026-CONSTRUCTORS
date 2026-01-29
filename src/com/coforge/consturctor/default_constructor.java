package com.coforge.consturctor;

public class default_constructor {
	
	public default_constructor() {
		System.out.println("This is the constructor block");
	}
	public void method() {
		System.out.println("This is the method block");
	}

	public static void main(String[] args) {
		default_constructor obj = new default_constructor();
		obj.method();

	}

}
