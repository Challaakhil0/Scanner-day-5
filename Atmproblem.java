package com.codegnan.Conditionalstatements;

import java.util.Scanner;

public class Atmproblem {

	public static void main(String[] args) {
		double balance=10000;
Scanner scanner =new Scanner(System.in);
double number = scanner.nextDouble();
if(number<=balance) {
	balance -= number;
	System.out.println("withdrawl succesful.remaining"+balance);
	
	
}else {
	System.out.println("insuficent funds");
}



	}
	

}
