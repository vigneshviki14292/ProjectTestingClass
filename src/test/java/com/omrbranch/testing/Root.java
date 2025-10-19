package com.omrbranch.testing;

public class Root {
	
	private void manager1() {
		System.out.println("install git bash");
	}
	
	private void manager1A() {
		System.out.println("git hub created");
	}
	
	private void manager1B() {
		System.out.println("push the code in master");
	}

	public static void main(String[] args) {
		Root r=new Root();
		r.manager1();
		r.manager1A();
		r.manager1B();
	}
}
