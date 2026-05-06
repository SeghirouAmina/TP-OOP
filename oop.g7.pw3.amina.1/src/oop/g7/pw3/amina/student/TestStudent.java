package oop.g7.pw3.amina.student;

public class TestStudent {
	public static void main(String[] args) {
      Student std = new Student("Amina",19,13);
      System.out.println(std);
      if(std.isPassed()) {
    	 System.out.println("is passed"); 
      }else {
    	 System.out.println("not passed");
      }
      
	}
}
