package model;

import java.sql.*;
import java.util.*;

public class SupplierDAO {
   static List<Supplier> data=new ArrayList<>();
   
   Connection createConnection() {
	   try {
		   String url="jdbc:mysql://localhost:3306/classicmodels";
		   String user="root";
		   String password="1234";
		   Class.forName("com.mysql.cj.jdbc.Driver");
		   Connection cn=DriverManager.getConnection(url, user, password);
		   return cn;
		   
	   }catch(Exception ex) {
		   System.out.println("mysql connect error "+ex.getMessage());
	   }
	   return null;
   }
   
   public boolean delete(int id) {
	   Connection cn=createConnection();
	   String sql="delete from classicmodels.suppliers  WHERE SUP_ID = ?";
	   	
	   try {
	        PreparedStatement st= cn.prepareStatement(sql);	       
	        st.setInt(1, id);
	        int rs=st.executeUpdate();
	        cn.close();
	        if(rs>0)
	        	  return true;
	        
	   }catch(Exception ex) {
		   System.out.println("delete Supplier error "+ex.getMessage());
	   }
	   return false;
   }
   public boolean update(int id, Supplier s) {
	   Connection cn=createConnection();
	   String sql="UPDATE classicmodels.suppliers SET SUP_NAME = ? ,STREET = ? ,CITY = ?, STATE = ? , ZIP = ? WHERE SUP_ID = ?";
	   	
	   try {
	        PreparedStatement st= cn.prepareStatement(sql);	       
	        st.setString(1, s.getSupName());
	        st.setString(2, s.getStreet());
	        st.setString(3, s.getCity());
	        st.setString(4, s.getState());
	        st.setString(5, s.getZip());
	        st.setInt(6, id);
	        int rs=st.executeUpdate();
	        cn.close();
	        if(rs>0)
	        	  return true;
	        
	   }catch(Exception ex) {
		   System.out.println("Update Supplier error "+ex.getMessage());
	   }
	   return false;
   }
   
   public boolean add(Supplier s) {
	   Connection cn=createConnection();
	   String sql="INSERT INTO classicmodels.suppliers(SUP_ID,SUP_NAME,STREET,CITY,STATE,ZIP)VALUES(?,?,?,?,?,?)";
	   try {
	        PreparedStatement st= cn.prepareStatement(sql);
	        st.setInt(1, s.getSupId());
	        st.setString(2, s.getSupName());
	        st.setString(3, s.getStreet());
	        st.setString(4, s.getCity());
	        st.setString(5, s.getState());
	        st.setString(6, s.getZip());
	        int rs=st.executeUpdate();
	        cn.close();
	        if(rs>0)
	        	  return true;
	        
	   }catch(Exception ex) {
		   System.out.println("add Supplier error "+ex.getMessage());
	   }
	   return false;
   }
   
   public List<Supplier> getAll(){
	   data=new ArrayList<>();
	   Connection cn=createConnection();
	   String sql="select * from classicmodels.Suppliers";   
	   
	   try {
		   Statement st=cn.createStatement();
		   ResultSet rs=st.executeQuery(sql);
		   while(rs.next()) {
			  int sid=rs.getInt("SUP_ID");   
			  String name=rs.getString("SUP_NAME");
			  String street=rs.getString("street");
			  String city=rs.getString("city");
			  String state=rs.getString("state"); 
			  String zip=rs.getString("zip");
			  Supplier s1=new Supplier(sid,name,street,city,state,zip);
			  data.add(s1);
		   }
		   cn.close();
		   
	   }catch(Exception ex) {
		   System.out.println("getAll() error "+ex.getMessage()); 
	   }
	   return data;
   }
   
}
