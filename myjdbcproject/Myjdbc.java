package com.myjdbcproject;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class Myjdbc {
	
	
	public static void main(String[] args) {
		
		 String url = "jdbc:mysql://localhost:3306/jdbcproject";
	     String user = "root";
	     String pass = "root";
		
		
		 try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		 } catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		 }
		 
		 
		 try 
		 {
			Connection con=DriverManager.getConnection(url, user, pass);
		
			if(con!=null)
			{
				System.out.println("yes");
			}
			else
			{
				System.out.println("not");
			}
		 
			
//			Statement stmt=con.createStatement();
//			
//			String query="insert into empinfo values(101,"Ram",50000)";
//			
//			int rows=stmt.executeUpdate(query);
//			
			
			
			//----------------------------------------insert data------------------------------------------
//			
			Scanner sc=new Scanner(System.in);
			String query="insert into empinfo values(?,?,?)";
		    PreparedStatement pstmt=con.prepareStatement(query);
			
		    System.out.println("enter id");
		    int id=sc.nextInt();
		    
		    sc.nextLine();
		    
		    System.out.println("enter name");
		    String empname=sc.nextLine();
		    
		    System.out.println("enter salary");
		    int salary=sc.nextInt();
		    
			
			
			pstmt.setInt(1, id);
			pstmt.setString(2,empname);
			pstmt.setInt(3,salary);
			
			
			int rows=pstmt.executeUpdate();
			
			if(rows>0)
			{
				System.out.println("yes");
			}
			else
			{
				System.out.println("not");
			}
		

			
			
			
			//---------------------------------------resultset------------------------------------
//			String str="Select * from empinfo";
//			
//			ResultSet rs=pstmt.executeQuery(str);
//			
//			while(rs.next())
//			{
//				System.out.println(rs.getInt("id")+"  "+rs.getString("empname")+"  "+rs.getInt("salary"));
//			}
//			
			
			//---------------------------------update data-------------------------------------
//			String query1="Update empinfo set salary=60000 where id=102";
//			
//			int Rows=pstmt.executeUpdate(query1);
//			
//			if(rows>0)
//			{
//				System.out.println("yes update");
//			}
//			else
//			{
//				System.out.println("no");
//			}
			
			
			//--------------------------------------delete data---------------------------------------
//			String query11="Delete from empinfo where id=102";
//			
//            int Row=pstmt.executeUpdate(query11);
//			
//			if(rows>0)
//			{
//				System.out.println("yes deleted");
//			}
//			else
//			{
//				System.out.println("no");
//			}
			
			
			
			
			
			
		 } catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
