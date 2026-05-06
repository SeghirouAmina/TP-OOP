package oop.g7.pw3.amina.student;

public class Student extends Person{
      private double grade;
   //Constructor
   public Student(String name,int age,double grade) {
	  super(name,age);
	  this.grade = grade;
   }
   public boolean isPassed() {
      	return grade >= 10;
   }
 @Override 
    public String toString() {
	  return super.toString() + " - Grade:" + grade;
    }
    
}