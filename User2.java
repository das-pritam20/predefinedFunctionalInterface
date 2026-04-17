/*
Scenario:
In a billing system, once a bill is computed, the system should:

Apply a discount to the total amount

Display the final bill summary

Requirement:
Write a Java program that:

Defines a Bill class with id, name, amount, and discount (as a percentage)

Uses two Consumer<Bill> instances:

One to apply the discount and compute the new amount

Another to print the bill summary

Chain them using .andThen()

Apply the combined consumer to a list of bills

Class and Method Structure:
Class: Bill
Attributes:
int id
String name
double amount
double discount (e.g., 10 for 10%)

Constructor:
Bill(int id, String name, double amount, double discount)

Sample Input:
Bill[] bills = {
    new Bill(301, ""Ethan"", 5000, 10),
    new Bill(302, ""Sophie"", 3000, 5)
};

Expected Output:
Discount Applied: ₹500 for Ethan
Final Bill for Ethan: ₹4500

Discount Applied: ₹150 for Sophie
Final Bill for Sophie: ₹2850

Hint:
Use Consumer<Bill> like:
Consumer<Bill> applyDiscount = b -> {
    double discountAmt = b.amount * b.discount / 100;
    System.out.println(""Discount Applied: ₹"" + (int)discountAmt + "" for "" + b.name);
    b.amount -= discountAmt;
};

Consumer<Bill> printSummary = b ->
    System.out.println(""Final Bill for "" + b.name + "": ₹"" + (int)b.amount);

Consumer<Bill> billingProcess = applyDiscount.andThen(printSummary);
Loop through:
for (Bill b : bills) {
    billingProcess.accept(b);
    System.out.println(); // For spacing
} 

*/

package com.nit.predefinedFunctionalInterface;

import java.util.Scanner;
import java.util.function.Consumer;

class Bill{
	int id;
	String name;
	double amount;
	double discount;
	public Bill(int id, String name, double amount, double discount) {
		super();
		this.id = id;
		this.name = name;
		this.amount = amount;
		this.discount = discount;
	}
//	public double calculateDiscount() {
//		return (discount*amount/100.0);
//	}
//	public double calculateFinalPrice() {
//		return amount - (discount*amount/100.0);
//	}
}

public class User2 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Enter no of bills:");
		int size = Integer.parseInt(scanner.nextLine());
		
		Bill[] bills = new Bill[size];
		for(int index = 0; index<bills.length; index++) {
			System.out.println("Enter bill " + (index+1) + " details:");
			System.out.println("Enter the bill id:");
			int id = Integer.parseInt(scanner.nextLine());
			System.out.println("Enter the name:");
			String name = scanner.nextLine();
			System.out.println("Enter the amount:");
			double amount = Double.parseDouble(scanner.nextLine());
			System.out.println("Enter the discount percentage:");
			double discount = Double.parseDouble(scanner.nextLine());
			bills[index] = new Bill(id, name, amount, discount);
		}
		
//		Consumer<Bill> billCalculator = (obj) -> {
//			System.out.println("Discount Applied: Rs."+obj.calculateDiscount()+" for "+obj.name+"\n"
//					+ "Final Bill for "+obj.name+": Rs."+obj.calculateFinalPrice());
//		};
		
		Consumer<Bill> applyDiscount = b -> {
			   double discountAmt = b.amount * b.discount / 100;
			   System.out.println("Discount Applied: Rs" + (int)discountAmt + " for " + b.name);
			   b.amount -= discountAmt;
		};

			Consumer<Bill> printSummary = b ->
			    System.out.println("Final Bill for " + b.name + ": Rs." + (int)b.amount);

			Consumer<Bill> billingProcess = applyDiscount.andThen(printSummary);
		/* andThen() -> is a pre-defined method present in Consumer pre-defined Functional Interface which first executes
		   the first Consumer implementation and then the next one. The implementation that is to be executed first is
		   kept first and the next one is passed as an argument to the andThen().
		   for example, applyDiscount.andThen(printSummary)  
		   		Here, first applyDiscount will be executed and then the printSummary.     */
			for (Bill b : bills) {
			    billingProcess.accept(b);
			    System.out.println(); // For spacing
			}
//		for (Bill b : bills) {
//			billCalculator.accept(b);
//		}
	}
}
