package oop.g7.pw3.amina.student;

public class Person {
    private String name;
    private int age;
    //Constructor
    public Person(String name,int age) {
    	this.name = name;
    	this.age = age;
    }
    public void setName(String name) {
    	this.name = name;
    }
    public String getName(String name) {
    	return name;
    }
    public void setAge(int age) {
    	this.age = age;
    }
    public int getAge(int age) {
    	return age;
    }
    public  String toString () {
    	return "Name:" + name + " - " + "Age:" + age; 
    }
}
