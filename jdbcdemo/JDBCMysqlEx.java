//package com.jdbcdemo;
//
//import java.sql.Connection;
//
//import java.sql.DriverManager;
//import java.sql.PreparedStatement;
//import java.sql.SQLException;
//import java.sql.Statement;
//
//public class JDBCMysqlEx {
//
//	public static void main(String[] args) {
//
//		String url="jdbc:mysql://localhost:3306/employee";
//		String user="root";
//		String pass="root";
//		
//		try
//		{
//			Class.forName("com.mysql.cj.jdbc.Driver");
//			
//		}
//		catch(ClassNotFoundException e)
//		{
//			e.printStackTrace();
//			
//		}
//		
//		
//		try 
//		{
//			Connection con=DriverManager.getConnection(url,user,pass);
//			
//			if(con!=null)
//			{
//				System.out.println("Database connected successfully");
//			}
//			else
//			{
//				System.out.println("Not Connected");
//			}
//			
//			String query="insert into employee values(?,?,?)";
//			PreparedStatement pstmt=con.prepareStatement(query);
//			
//			pstmt.setInt(1, 102);
//			pstmt.setString(2,"Name");
//			pstmt.setDouble(3,40000);
//			
//			
//			int rows=pstmt.executeUpdate();
//				
//				if(rows>0)
//				{
//					System.out.println("data inserted");
//				}
//				else
//				{
//					System.out.println("not inserted");
//				}
//					
//		}
//		catch(SQLException e)
//		{
//			e.printStackTrace();
//			
//		}
//	}
//
//}




package com.jdbcdemo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class JDBCMysqlEx {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/employee";
        String user = "root";
        String pass = "root";

        try {
            // Load MySQL Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Create Connection
            Connection con = DriverManager.getConnection(url, user, pass);

            if (con != null) {
                System.out.println("Database connected successfully");
            }

            // SQL Insert Query (FIXED)
            String query = "INSERT INTO emp (id, name, salary) VALUES (?, ?, ?)";

            PreparedStatement pstmt = con.prepareStatement(query);

            pstmt.setInt(1, 105);
            pstmt.setString(2, "sita");
            pstmt.setDouble(3, 40000);

            int rows = pstmt.executeUpdate();

            if (rows > 0) {
                System.out.println("Data inserted successfully");
            } else {
                System.out.println("Data not inserted");
            }

            // Close resources
            pstmt.close();
            con.close();

        } catch (ClassNotFoundException e) {
            System.out.println("MySQL Driver not found");
            e.printStackTrace();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

