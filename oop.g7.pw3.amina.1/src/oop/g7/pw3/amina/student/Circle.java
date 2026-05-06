package oop.g7.pw3.amina.student;

public class Circle extends Shape{
       private double radius;
      //Constructor
       public Circle(double radius) {
    	   this.radius = radius;
       }
       double area() {
    	   return 3.14 * radius * radius;
       }
       double perimeter() {
    	   return 2 * 3.14 * 3.14;
       }
}
