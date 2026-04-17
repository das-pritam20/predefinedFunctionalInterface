/*
 Scenario:
During a company-wide event, the HR department wants to send a personalized
greeting message to every employee based on their name and department.

Requirement:
Write a Java program that:

Defines an Employee class with name and dept fields

Uses a Consumer<Employee> to generate and print greetings

Uses .accept() to apply the greeting logic on each employee

Class and Method Structure:
Class: Employee
Attributes:
String name
String dept

Constructor:
Employee(String name, String dept)
Sample Input:
Employee[] employees = {
    new Employee(""Jake"", ""IT""),
    new Employee(""Nina"", ""HR"")
};

Expected Output:
Hello Jake from IT department!
Hello Nina from HR department!
 */

package com.nit.predefinedFunctionalInterface;

import java.util.Scanner;
import java.util.function.Consumer;

class Employee{
	String name;
	String dept;
	public Employee(String name, String dept) {
		super();
		this.name = name;
		this.dept = dept;
	}
}

public class User1 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Enter the no of Employees:");
		int size = Integer.parseInt(scanner.nextLine());
		
		Employee employees[] = new Employee[size];
		for(int index = 0; index<employees.length; index++) {
			System.out.println("Enter Employee " + (index+1) + " details:");
			System.out.println("Enter the Employee name:");
			String name = scanner.nextLine();
			System.out.println("Enter the department:");
			String department = scanner.nextLine();
			employees[index] = new Employee(name, department);
		}
		
		Consumer<Employee> consumer = (obj) -> {
			System.out.println("Hello "+obj.name+" from "+obj.dept+" department!");
		};
		
		for(Employee emp : employees) {
			
			consumer.accept(emp);
		}
	}
}
