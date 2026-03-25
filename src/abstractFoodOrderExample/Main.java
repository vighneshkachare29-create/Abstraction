package abstractFoodOrderExample;

import java.util.Scanner;

public class Main {

	   public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);
	        Order o=null;

	        System.out.println("---- Welcome to Food Delivery App ----");
	        System.out.println("1. Burger");
	        System.out.println("2. Pizza");
	        System.out.println("3. Pasta");
	        
	        System.out.print("Enter your choice: ");
	       int ch = sc.nextInt();
	      

	        switch(ch) {
	            case 1-> o=new Burger(); 
	            case 2-> o=new Pizza();
	            case 3-> o=new Pasta();
	        
	    }
	        
	        o.placeOrder();
	        
	        
	   }
}

