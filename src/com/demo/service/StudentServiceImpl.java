package com.demo.service;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import com.demo.dao.*;
import java.util.*;
import com.demo.beans.*;
public class StudentServiceImpl implements StudentService {
       StudentDao sdao= new StudentDaoImpl();
	@Override
	public boolean addStudent() {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter id");
		int id=sc.nextInt();
		System.out.println("enter name");
		String name=sc.next();
		System.out.println("enter marks");
		int marks=sc.nextInt();
		System.out.println("enter birthdate (yyyy-mm-dd)");
		String date=sc.next();
		LocalDate ldt =LocalDate.parse(date, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
		Students s =new Students(id,name,marks,ldt);
		return sdao.addstudent(s);
	}

}
