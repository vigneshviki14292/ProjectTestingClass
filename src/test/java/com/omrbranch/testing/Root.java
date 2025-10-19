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
	
	public static void main(String[] args) {
		Root r=new Root();
		r.manager1();
		r.manager1A();
		r.manager1B();
		r.tester1();
		r.tester1A();
		r.tester1B();
	}
}
