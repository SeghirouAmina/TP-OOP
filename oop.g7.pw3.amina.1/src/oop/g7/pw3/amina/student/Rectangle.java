package oop.g7.pw3.amina.student;

public class Rectangle extends Shape {
    private double length;
    private double width;
    //Constructor
     public Rectangle (double length,double width) {
    	 this.length = length;
    	 this.width = width;
     }
     double area() {
    	 return length * width;
     }
     double perimeter () {
    	 return (length + width)*2;  
     }    
}
