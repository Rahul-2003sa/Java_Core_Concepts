package com;


interface Bank{
	public abstract void ROI() ;
	public abstract void deposit();
	public default void loan() {
		System.out.println("default method:: Loan Approved");
	}
	public static void ATM() {
		System.out.println("Access the Bank services");
	}
	
}
class SBI implements Bank{
	public void ROI() {
		System.out.println("Interest is 12%");
	}
	public void deposit() {
		System.out.println("deposit 500000");
	    Bank.ATM();
	}
	public void loan() {
		System.out.println("default method:: Loan Approved for 10 lakhs SBI BANk..........");
	}
}
class ICICI implements Bank{
	public void ROI() {
		System.out.println("Interest is 15%");
	}
	public void deposit() {
		System.out.println("deposit is 100000");
	    Bank.ATM();
	}
	public void loan() {
		System.out.println("default method:: Loan Approved for 15 lakhs ICICI Bank.............");
	}
}


public class Demo {
	public static void main(String args[]) {
		SBI s=new SBI();
		s.deposit();s.ROI();s.loan();
		ICICI c=new ICICI();
		c.deposit();c.ROI();c.loan();
	}
}
