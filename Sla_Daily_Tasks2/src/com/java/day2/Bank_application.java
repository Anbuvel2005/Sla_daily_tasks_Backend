package com.java.day2;
import java.util.Scanner;

public class Bank_application {

	double deposit(double initial,double deposit) {
		return initial + deposit;
	}
	
	double withdraw(double balance,double withdraw) {
		return balance - withdraw;
		
	}
	
	void displayTransactionSummary(double initial,double deposit,double withdrawn,double final_balance) {
		System.out.print("Initial Balance: "+initial);
		System.out.print("Deposited: "+deposit);
		System.out.print("Withdrawn: "+withdrawn);
		System.out.print("Final Balance: "+final_balance);
		
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		Bank_application obj = new Bank_application();
		
		System.out.println("Enter the initial Balance: ");
		double initial_bal = sc.nextInt();
		
		System.out.println("Enter the Deposited: ");
		double Deposit = sc.nextInt();
		
		System.out.println("Enter the Withdrawal amount: ");
		double Withdraw = sc.nextInt();
		
		
		
		double balance = obj.deposit( initial_bal,Deposit);
		double final_balance = obj.withdraw(balance, Withdraw);
		obj.displayTransactionSummary(initial_bal,Deposit,Withdraw,final_balance);
		

	}

}
