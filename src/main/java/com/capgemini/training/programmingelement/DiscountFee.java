package com.capgemini.training.programmingelement;
public class DiscountFee{
	public static void main(String[] args){
		double fees = 125000;
		double discountpercent = 10;
		double discountamt = (fees*discountpercent)/100;
		double discountfee = fees-discountamt;
		System.out.println("The discount amount is INR"+discountamt+"and final discounted fee is INR"+discountfee);
	}
}
