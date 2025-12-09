package com;


abstract class ReserveBank{
	ReserveBank(){}
	void display() {
		System.out.println("Welcome to Bank");
	}
	abstract void ROI();
}

class Sbi extends ReserveBank{
	void ROI() {
		System.out.println("The Interest rates are 10% in SBI");
	}
}

class Hdfc extends ReserveBank{
	void ROI() {
		System.out.println("The Interest rates are 12% in HDFC");
	}
	
}
public class Bank {
	public static void main(String args[]) {
		Sbi s=new Sbi();s.display();
		s.ROI();
		Hdfc h=new Hdfc();h.display();h.ROI();
	}
}
