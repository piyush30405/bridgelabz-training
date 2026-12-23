package com.capgemini.training.controlflow;
import java.util.Scanner;

class Smallest{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the first number:");
		int first = sc.nextInt();
		System.out.print("Enter the second number:");
		int second = sc.nextInt();
		System.out.print("Enter the third number:");
		int third = sc.nextInt();
		
		if ((first<second)&&(first<third)){
			System.out.println("Is the first number the smallest? Yes");
		}
		else{
			System.out.println("Is the first number the smallest? No");
		}
		sc.close();
	}
}
