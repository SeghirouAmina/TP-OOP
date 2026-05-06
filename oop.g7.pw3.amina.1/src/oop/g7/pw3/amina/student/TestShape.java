package oop.g7.pw3.amina.student;

public class TestShape {
      public static void main(String[] args) {
    	  Shape rectangle = new Rectangle(9,4);
    	  System.out.println("rectangle area:" + rectangle.area());
    	  System.out.println("rectangle perimeter:" + rectangle.perimeter() );
    	  Shape circle = new Circle (4);
    	  System.out.println("circle area:" + circle.area());
    	  System.out.println("circle perimeter:" + circle.perimeter());
      }
}
