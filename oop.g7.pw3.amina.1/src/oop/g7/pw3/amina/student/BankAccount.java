package oop.g7.pw3.amina.student;

public class BankAccount {
      private String ownerName;
      private double balance;
      //constructor
       public BankAccount(String ownerName,double balance) {
    	   this.ownerName = ownerName;
    	   this.balance = balance;
       }
  
  public void deposit(double amount) {
	  if(amount > 0 ) {
		  balance += amount;  
	  } 
  }
  public void withdraw(double amount) {
	  if(balance >= amount && amount > 0) {
		  balance -=amount;   
	  } 
  }	 
  public String getOwnerName() {
	  return ownerName;
  }
  public double getBalence() {
	  return balance;
  }
  public String toString() {
	  return "[" + ownerName +"]" + "-" + balance ;
  }
  public void setOwnerName(String ownerName) {
	  this.ownerName = ownerName;
  }
  public void setBalence(double balance) {
	  this.balance = balance;
  } 
}
