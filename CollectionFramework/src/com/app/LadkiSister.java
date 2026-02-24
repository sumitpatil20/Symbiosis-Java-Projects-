package com.app;

public class LadkiSister {
 private int id ;
 private String name;
 private int age;
 private String address ;
 private int income;
 private long number;
 public LadkiSister(int id, String name, int age, String address, int income, long number) {
	super();
	this.id = id;
	this.name = name;
	this.age = age;
	this.address = address;
	this.income = income;
	this.number = number;
}
 @Override
public String toString() {
	return "LadkiSister [id=" + id + ", name=" + name + ", age=" + age + ", address=" + address + ", income=" + income
			+ ", number=" + number + "]";
}
 public int getId() {
	return id;
 }
 public void setId(int id) {
	this.id = id;
 }
 public String getName() {
	return name;
 }
 public void setName(String name) {
	this.name = name;
 }
 public int getAge() {
	return age;
 }
 public void setAge(int age) {
	this.age = age;
 }
 public String getAddress() {
	return address;
 }
 public void setAddress(String address) {
	this.address = address;
 }
 public int getIncome() {
	return income;
 }
 public void setIncome(int income) {
	this.income = income;
 }
 public long getNumber() {
	return number;
 }
 public void setNumber(long number) {
	this.number = number;
 }
}
