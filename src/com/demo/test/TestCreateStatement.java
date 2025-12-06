package com.demo.test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class TestCreateStatement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Connection conn=null;
		try
		{
			DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());
			String url="jdbc:mysql://192.168.10.117:3306/dac48?useSSL=false";
			conn=DriverManager.getConnection(url,"dac48","welcome");
			if(conn!=null) {
				System.out.println("Connection Done");
			}else {
				System.out.println("Connection Not Done");
			}
			Statement st=conn.createStatement();
			ResultSet rt=st.executeQuery("Select * from students ");
			while(rt.next()) {
				System.out.println("Student ID:" +rt.getInt(1));
				System.out.println("Student Name:"+rt.getString(2));
				System.out.println("Student Marks:"+rt.getInt(3));
			    System.out.println();    
			}
			int id=2;
			String name="meow";
			int marks=89;
			String dob="2010-12-12";
			LocalDate DOB=LocalDate.parse(dob, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
//		    String sqlDate=DOB.toString();
		    String Query="insert into students values("+id+",'"+name+"',"+marks+",'"+DOB+"')";
		    System.out.println(Query);
		    int n=st.executeUpdate(Query);
		    if(n>0) {
		    	System.out.println("Query Executed");
		    }else {
		    	System.out.println("Somthing Went Wrong");
		    }
		}catch(SQLException e){
			System.out.println(e.getMessage());
			e.printStackTrace();
		}finally {
			try {
				conn.close();
			}catch(SQLException e) {
				System.out.println(e);
				e.printStackTrace();
			}
		}

	}

}
