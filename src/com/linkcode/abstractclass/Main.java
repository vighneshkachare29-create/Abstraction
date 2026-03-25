package com.linkcode.abstractclass;

//import java.util.Scanner;

abstract public class Main extends ATM {
	
	public static void main(String [] args) {
		//Scanner sc = new Scanner(System.in);
		ATM atm=new ATMImpl();
		atm.withdraw(300);
		atm.deposit(200);
		atm.checkBalance();
		
		 //System.out.println("1.Withdraw");
	       // System.out.println("2.Deposit");
	       // System.out.println("3.Check Balance");

	//        System.out.print("Enter Choice: ");
	  //      int choice = sc.nextInt();

	    //    switch (choice) {

	        //    case 1:
	         //       System.out.print("Enter amount to withdraw: ");
	          //      double w = sc.nextDouble();
	            //    atm.withdraw(w);
	              //  break;

	            //case 2:
	           //     System.out.print("Enter amount to deposit: ");
	              //  double d = sc.nextDouble();
	               // atm.deposit(d);
	//                break;
//
	            //case 3:
	             //   atm.checkBalance();
	//                break;
//
//	            default:
	           //     System.out.println("Invalid Choice");
		
	}
	
	}

