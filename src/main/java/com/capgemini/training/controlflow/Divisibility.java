package com.capgemini.training.controlflow;
import java.util.Scanner;

public class Divisibility{
	public static void main(String[] arg){
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter the number:");
		int num = sc.nextInt();
		if (num%5==0){
			System.out.println("Is the number"+num+"divisible by 5? Yes");
		}
		else{
			System.out.println("Is the number"+num+"divisible by 5? No");
		}
		sc.close();
	}
}
