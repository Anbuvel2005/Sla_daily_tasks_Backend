package com.java.day2;

public class ElectricityBill {
	
double	calculateBill(double units) {
	return units <=100? units * 2:
		units>=100 && units<= 200?(100*2)+(units*3):
			(100*2)+(100*3)+(units-200)*5;
	
}

  double addFixedCharge(double bill) {
	  return bill + 50;
	
}

  void display(double bill,double Fixed_charges,double Final_bill) {
	  System.out.println("Energy charge: "+bill);
	  System.out.println("Fixed charge: "+Fixed_charges);
	  System.out.println("Final bill: "+Final_bill);
	  }
  
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ElectricityBill obj = new ElectricityBill();
		int Fixed_charge = 50;
		double bill =obj.calculateBill(250);
		double Final_amt = obj.addFixedCharge(bill);
		obj.display(bill, Fixed_charge,Final_amt);
	

	}

}
