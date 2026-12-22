package com.capgemini.training.programmingelement;
import java.util.*;
public class KmToMile{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		double km;
		System.out.println("Enter distance in KM:");
		km = sc.nextDouble();
		double miles = km/1.6;
		System.out.println("The total miles is"+miles+"for the given"+km+"KMs");
		sc.close();
	}
}
