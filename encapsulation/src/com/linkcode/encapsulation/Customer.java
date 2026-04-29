package com.linkcode.encapsulation;

public class Customer {
	
	private int Accno;
	String Name;
	int Age;
	String Address;
	long Mobile;
	private double Bankbalance;
	private String Pass;
	public Customer(int accno, String name, int age, String address, long mobile, double bankbalance,String pass) {
		this.Accno = accno;
		this.Name = name;
		this.Age = age;
		this.Address = address;
		this.Mobile = mobile;
		this.Bankbalance = bankbalance;
		this.Pass=pass;
	}
	
	public String getPass() {
		return this.Pass;
	}
	public int getAccno() {
		return this.Accno;
	}
	public void setAccno(int no) {
		this.Accno=no;	
	}
	
	public double getBankbalance() {
		return this.Bankbalance;
	}
	public void setBankbalance(double amount) {
		this.Bankbalance+=amount;
	}
	
	
	public void diaplayInfo() {
		System.out.println("Account no       : "+Accno);
		System.out.println("Customer Name    : "+Name);
		System.out.println("Customer Age     : "+Age);
		System.out.println("Customer Address : "+Address);
		System.out.println("Customer Mobile  : "+Mobile);
		System.out.println("Bank Balance     : "+Bankbalance);
		
	}

	public void withdraw(double amount) {
		System.out.println("WithDrawing Money......!!!");
		this.Bankbalance-=amount;
		System.out.println("Available Balance : "+this.Bankbalance);
		
	}

	public void deposite(double amount) {
		System.out.println("Depositing Money......!!!");
		this.Bankbalance+=amount;
		System.out.println("Available Balance : "+this.Bankbalance);	
	}
	
	

}
