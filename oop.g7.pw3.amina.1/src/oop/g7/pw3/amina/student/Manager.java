package oop.g7.pw3.amina.student;

public class Manager extends Employee {
      private double bonus;
      //Constructor
      public Manager (String name,double salary, double bonus) {
    	  super(name,salary) ;
    	  this.bonus = bonus;
      }
      public double getTotalSalary() {
    	 return  getSalary() + bonus;
      } 
   @Override
      public String toString() {
	    return super.toString() + " - bonus:" + bonus + " - " + "totalsalary:" + getTotalSalary();
   }
}
