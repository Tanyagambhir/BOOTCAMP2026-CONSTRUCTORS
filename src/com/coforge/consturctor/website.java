package com.coforge.consturctor;

public class website {
	String webname;
	int webAge;
	
	website (String name,int age) {
		this.webname=name;
		this.webAge=age;
	}
	public static void main (String args[]) {
		website obj1= new website("larry page and sergey brin",28);
		website obj2= new website("https://www.google.com",28);
		
		System.out.println(obj1.webname+ "" + obj1.webAge);
		System.out.println(obj2.webname+ "" + obj2.webAge);
		
		
	}

}
