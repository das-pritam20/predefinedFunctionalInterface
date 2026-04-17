/*
E-Commerce – Generate Unique Order ID
Scenario: An online store generates a unique order ID (e.g., ""ORD12345"") each time a new order is placed.

Requirement: Use Supplier<String> to generate an alphanumeric order ID.

Sample Input:
No input required.

Expected Output:
New Order ID: ORD84392*/

package com.nit.predefinedFunctionalInterface;

// import java.util.Random;
import java.util.function.Supplier;

public class ECommerce {
	public static String generateUniqueCode() {
		//new Random().nextInt(1000000);
		
		return "ORD" + ((int)Math.floor(1+Math.random()*100000));
	}
	public static String placeOrder(){
		Supplier<String> po = () -> {return generateUniqueCode();};
		return po.get();
	}
	public static void main(String[] args) {
		System.out.println(placeOrder());
		System.out.println(placeOrder());
		System.out.println(placeOrder());
		System.out.println(placeOrder());
		System.out.println(placeOrder());
	}
}
