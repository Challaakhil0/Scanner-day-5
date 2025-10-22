package com.codegnan.Conditionalstatements;

import java.util.Scanner;

public class BascicElse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner =new Scanner (System.in);
		System.out.println("enter Number");
		int number=scanner.nextInt();
		if(number>0) {
			System.out.println("the number"+number+"is positive");
			
		}else {
			System.out.println("the number"+number+"is negtive");
			
		}
System.out.println("Tins statement alwas execute");
	}

	}

}
