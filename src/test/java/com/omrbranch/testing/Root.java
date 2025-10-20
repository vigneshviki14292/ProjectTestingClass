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

	private void tester1() {
		System.out.println("project clone created");
	}
	private void tester1A() {
		System.out.println("Tester1 Check-out done");
	}
	private void tester1B() {
		System.out.println("Checked Status and code is Pushed");
	}
	private void tester2() {
		System.out.println("Project is cloned");
	}
	private void tester2A() {
		System.out.println("Tester2 is check-out");
	}
	private void tester2B() {
		System.out.println("Tester2 requsted for pull");
	}
	private void tester2C() {
		System.out.println("Tester2 requsted for pull again");

	}
	
	public static void main(String[] args) {
		Root r=new Root();
		r.manager1();
		r.manager1A();
		r.manager1B();
		r.tester1();
		r.tester1A();
		r.tester1B();
		r.tester2();
		r.tester2A();
		r.tester2B();
		r.tester2C();
		
	}
}
