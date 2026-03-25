package com.linkcode.abstractclass;

public class ATMImpl extends ATM{
	double balance=500;
	
	
	public void withdraw(double amount) {
		if(this.balance>amount) {
			this.balance-=amount;
			checkBalance();
		}
		else {
			System.out.println("Insufficient Balance");
		}
	}
	
	public void deposit(double amount) {
		  this.balance += amount;
	        System.out.println("Amount Deposited: " + amount);
	        checkBalance();
	        }
	
	public void checkBalance() {
		System.out.println("Available Balance: " + balance);
		
	}

}
