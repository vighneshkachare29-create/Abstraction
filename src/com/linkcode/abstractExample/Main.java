package com.linkcode.abstractExample;

import java.util.Scanner;

public class Main {
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		Payment p=null;
		
		System.out.println("Amount to Pay:5000");
		System.out.println("Payment Mode");
		System.out.println("1.CreditCard");
		System.out.println("2.UPI");
		System.out.println("3.COD");
		int ch=sc.nextInt();
		switch(ch) {
		case 1-> p=new CreditCard();
		case 2-> p=new UPIPayment();
		case 3-> p=new CashOnDelivery();
		}
			System.out.println("Enter Amount:");
			int amount=sc.nextInt();
			
			p.pay(amount);
			
		
	}

}
