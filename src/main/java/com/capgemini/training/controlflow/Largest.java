package com.capgemini.training.controlflow;
import java.util.Scanner;

class Largest{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the first Number:");
		int first = sc.nextInt();
		
		System.out.print("Enter the second Number:");
		int second = sc.nextInt();
		
		System.out.print("Enter the third Number:");
		int third = sc.nextInt();
		
		if ((first>second)&&(first>third)){
			System.out.println("Is the first number the largest? Yes");
			System.out.println("Is the second number the largest? No");
			System.out.println("Is the third number the largest? No");
		}
		else if((first<second)&&(second>third)){
			System.out.println("Is the first number the largest? No");
			System.out.println("Is the second number the largest? Yes");
			System.out.println("Is the third number the largest? No");
		}
		else{
			System.out.println("Is the first number the largest? No");
			System.out.println("Is the second number the largest? No");
			System.out.println("Is the third number the largest? Yes");
		}
		sc.close();
	}
}
