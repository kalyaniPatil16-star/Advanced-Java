package com.demo.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDate;

import com.demo.beans.Students;

public class StudentDaoImpl implements StudentDao {
	static Connection conn;
	static PreparedStatement addstudent;
	static {
		try {
		conn=DButil.getconnection();
		addstudent=conn.prepareStatement("insert into students value(?,?,?,?)");
		}catch(SQLException e){
			e.printStackTrace();
		}
	}
	@Override
	public boolean addstudent(Students s) {
		try {
			addstudent.setInt(1, s.getId());
			addstudent.setString(2, s.getName());
			addstudent.setInt(3, s.getMarks());
			addstudent.setDate(4, java.sql.Date.valueOf(s.getDOB()));
			int n=addstudent.executeUpdate();
			return n>0;
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return false;
	}

}
