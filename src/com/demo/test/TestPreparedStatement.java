package com.demo.test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class TestPreparedStatement {

	public static void main(String[] args) {
		Connection conn=null;
		try {
			DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());
			String url="jdbc:mysql://192.168.10.117:3306/dac48?useSSL=false";
			conn=DriverManager.getConnection(url, "dac48","welcome");
			if(conn!=null) {
				System.out.println("Connection Established");
			}else
			{
				System.out.println("Connection Not Established");
			}
			PreparedStatement prt=conn.prepareStatement("select * from students");
				ResultSet rt=prt.executeQuery();
				int count=0 ;
				while(rt.next()) {
					count++;
					System.out.println("Student Info : "+count);
					System.out.println("ID :"+rt.getInt(1));
					System.out.println("Name : "+rt.getString(2));
					System.out.println("Marks : "+rt.getInt(3));
					System.out.println("Date Of Birthday : "+rt.getDate(4));
				}
				PreparedStatement pt =conn.prepareStatement("insert into students values(?,?,?,?)");
		        int id=3;
		        String name="IronMan";
		        int marks=88;
		        String DOB="2010-11-11";
		        LocalDate ldt=LocalDate.parse(DOB,DateTimeFormatter.ofPattern("yyyy-MM-dd"));
		        String sd=ldt.toString();
		        pt.setInt(1, id);
		        pt.setString(2, name);
		        pt.setInt(3, marks);
		        pt.setDate(4, java.sql.Date.valueOf(sd));
		        int n=pt.executeUpdate();
		        if(n>0) {
		        	System.out.println("insertion done");
		        }else {
		        	System.out.println("something went Worng");
		        }
		}catch(SQLException e) {
			System.out.println(e);
			e.printStackTrace();
		}finally{
			try {
				conn.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
	    

	}

}
