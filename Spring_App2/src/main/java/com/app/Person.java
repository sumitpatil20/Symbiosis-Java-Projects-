package com.app;

public class Person {
private int age;
private String Name;
private String address;
public void getAge() {
	System.out.println("Age"+age);
}
public void setAge(int age) {
	this.age = age;
}
public void getName() {
	System.out.println("Name"+Name);
}
public void setName(String name) {
	Name = name;
}
public void getAddress() {
	System.out.println("Address"+address);
}
public void setAddress(String address) {
	this.address = address;
}
@Override
public String toString() {
	return "Person [age=" + age + ", Name=" + Name + ", address=" + address + "]";
}

}
