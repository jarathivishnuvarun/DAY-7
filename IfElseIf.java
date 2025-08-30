package com.codegnan.controlstatements;

import java.util.Scanner;

public class IfElseIf {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter city name: ");
		String city =sc.next();
		if(city.equalsIgnoreCase("Hyderabad")) {
			System.out.println("Hello Hydeabadi......Biryani Baguntundha...");
		
		}else {
			if(city.equalsIgnoreCase("Banglore")) {
				System.out.println("Hello Banglore ...... meghana biryani tinnara....");
			}if(city.equalsIgnoreCase("chennai")) {
				System.out.println("hii chennai.....okaadu>>>>>ghilli");
			}else {
				System.out.println("enter invalid city!!!");
			}
			sc.close();
			
		}

	}

}
