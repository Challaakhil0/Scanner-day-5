package com.codegnan.Conditionalstatements;

import java.util.Scanner;

public class ATMOperations {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		double balance =50000;
		int pin=1234;
		int enteredPin;
		System.out.println("Enter your pin");
		enteredPin=scanner.nextInt();
		if(enteredPin !=pin) {
			System.out.println("Invalid pin.Existing");
			return;
		}
		int choice;
		do {
			System.out.println("|=================||");
			System.out.println("||==========ATM MENU=====|");
			System.out.println("1.DEPOSITE");
			System.out.println("2.WITHDRAW");
			System.out.println("3.EXIT");
			System.out.println("ENTER YOUR CHOICE");
			choice=scanner.nextInt();
			switch(choice) {
			case 1:	System.out.println("ENTER DEPOSITE AMOUNT");
			double depositeAmount=scanner.nextDouble();
			if(depositeAmount%100!=0) {
				System.out.println("plese Deposite multiples of hunderads"+"like[700,1000,2000]");
				
			}else {
				if(depositeAmount<500) {
					System.out.println("plese deposite more than 500 rupess");
					
				}else {
					balance+=depositeAmount;
					System.out.println("Deposited:");
				}
			}
	
			}	
	}
		
	}

}
