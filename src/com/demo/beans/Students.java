package com.demo.beans;

import java.time.LocalDate;

public class Students {
	private int id;
	private String name;
	private int marks;
	LocalDate DOB;
	
	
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


	public int getMarks() {
		return marks;
	}


	public void setMarks(int marks) {
		this.marks = marks;
	}


	public LocalDate getDOB() {
		return DOB;
	}


	public void setDOB(LocalDate dOB) {
		DOB = dOB;
	}


	@Override
	public String toString() {
		return "Students [id=" + id + ", name=" + name + ", marks=" + marks + ", DOB=" + DOB + "]";
	}


	public Students(int id, String name, int marks, LocalDate dOB) {
		super();
		this.id = id;
		this.name = name;
		this.marks = marks;
		DOB = dOB;
	}

}
