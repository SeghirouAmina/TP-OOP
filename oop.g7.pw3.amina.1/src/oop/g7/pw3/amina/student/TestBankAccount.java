package oop.g7.pw3.amina.student;

public class TestBankAccount {
     public static void main(String[] args) {
    	 BankAccount account1 = new  BankAccount("Amina" ,2000.0);
    	 System.out.println(account1);
    	 account1.deposit(100.0);
    	 System.out.println("The balance after adding money: " +account1);
    	 account1.withdraw(100.0);
    	 System.out.println("The balance after removing money: " +account1);
    	 account1.setOwnerName("Imane");
    	 account1.setBalence(3000.0);
    	 System.out.println(account1);
     }
}
  