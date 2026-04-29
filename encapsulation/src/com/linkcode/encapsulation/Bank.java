package com.linkcode.encapsulation;

import java.util.Scanner;

public class Bank {
	
	static Scanner sc=new Scanner (System.in);
	static Customer c1;
	
	public static void main(String[] args) {
		boolean flag=true;
		while(flag) {
			System.out.println();
			System.out.println("-------- Welcome To SBI -------");
			System.out.println("1.Create Account");
			System.out.println("2.Check Balance");
			System.out.println("3.Withdraw Money");
			System.out.println("4.Deposite Money");
			System.out.println("5.Exit");
			System.out.println();
			System.out.println("Enter Your Choice");
			int ch =sc.nextInt();
			switch (ch) {
			case 1: {
				System.out.println("Enter Your Name");
				String Name=sc.next();
				System.out.println("Enter Your Age ");
				int Age=sc.nextInt();
				System.out.println("Enter Your Address");
				String Address=sc.nextLine();
				sc.nextLine();
				System.out.println("Enter Your Mobile no");
				long Mobile=sc.nextLong();
				System.out.println("Enter Your Amount");
				double Amount=sc.nextDouble();
				int Accno=((int)Math.random()*10000);
				System.out.println("Your Account Number Is : "+Accno);
				System.out.println("Set a Password");
				String pass=sc.next();
				c1=new Customer(Accno, Name, Age, Address, Mobile, Amount,pass);
				System.out.println("Account Created Successfully");
				break;
			}
			case 2: {
				System.out.println("Available Balance : "+c1.getBankbalance());
				break;
				
			}
			case 3: {
				System.out.println("Enter the Account no.");
				int acc=sc.nextInt();
				System.out.println("Enter the Password");
				String pass=sc.next();
				if(acc==c1.getAccno()&&pass.equals(c1.getPass())) {
					System.out.println("Enter Amount to Withdraw");
					double amount=sc.nextDouble();
					if(c1.getBankbalance()>amount) {
						c1.withdraw(amount);
					}else {
						System.out.println("Low Bank Balance");
					}
				}
				else {
					System.out.println("User Not Present or Invalid Pin");
				}
				break;
			}
			case 4: {
				System.out.println("Enter the Account no.");
				int acc=sc.nextInt();
				System.out.println("Enter the Password");
				String pass=sc.next();
				if(acc==c1.getAccno()&&pass.equals(c1.getPass())) {
					System.out.println("Enter the Amount To Deposite");
					double amount=sc.nextDouble();
					c1.deposite(amount);
				}else {
					System.out.println("User Not Present or Invalid Pin");
				}
				break;
			}
			case 5: {
				flag=false;
				System.out.println("Exiting....Thank You...!!!");
				break;
			}
			
			default:
				System.out.println("InValid Choice");
				break;
			}
		}
	}

}
