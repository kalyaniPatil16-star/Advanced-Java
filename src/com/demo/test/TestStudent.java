package com.demo.test;
import java.util.*;

import com.demo.service.StudentService;
import com.demo.service.StudentServiceImpl;
public class TestStudent {

	public static void main(String[] args) {
		// TODO Auto-generated method stub 
		Scanner sc = new Scanner(System.in);
		int choice=0;
		do {
			StudentService Sserv =new StudentServiceImpl();
			System.out.println("1. add new student\n2. delete student\n3. modify student");
			System.out.println("4.find by Id\n5. display all\n6. display in sorted order\n7. exit");
			System.out.println("choice :");
			choice =sc.nextInt();
			switch(choice) {
			case 1->{
				boolean status=Sserv.addStudent();
				if(status) {
					System.out.println("student added successfully");
				}else {
					System.out.println("Not added");
				}
			}
			}
		}while(choice!=10);
	       
		}

}
