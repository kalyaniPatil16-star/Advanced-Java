package com.demo.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DButil {
	static Connection conn =null;
	
	
	public static Connection getconnection() {
		if(conn==null) {
			
				try {
					DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());
                    String url ="jdbc:mysql://192.168.10.117:3306/dac48?useSSL=false";	
                    conn=DriverManager.getConnection(url,"dac48","welcome");
				} catch (SQLException e) {
					
					e.printStackTrace();
				}
				}
		return conn;
	}
	
	public static void closeConnection() {
		if(conn!=null) {
			try {
				conn.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}

}
