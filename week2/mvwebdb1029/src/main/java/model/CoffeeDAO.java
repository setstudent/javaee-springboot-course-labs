package model;

import java.sql.*;
import java.util.*;

public class CoffeeDAO {	

	Connection createConnection() {
		try {
			String url = "jdbc:mysql://localhost:3306/classicmodels";
			String user = "root";
			String password = "1234";
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection cn = DriverManager.getConnection(url, user, password);
			return cn;

		} catch (Exception ex) {
			System.out.println("mysql connect error " + ex.getMessage());
		}
		return null;
	}
	public boolean delete(String name) {
		   Connection cn=createConnection();
		   String sql="delete from classicmodels.coffees  WHERE COF_NAME = ?";
		   	
		   try {
		        PreparedStatement st= cn.prepareStatement(sql);		        
		        st.setString(1, name);		        
		        int rs=st.executeUpdate();
		        cn.close();
		        if(rs>0)
		        	  return true;
		        
		   }catch(Exception ex) {
			   System.out.println("Delete Coffee error "+ex.getMessage());
		   }
		   return false;
	   }
	public boolean update(String name, Coffee c) {
		   Connection cn=createConnection();
		   String sql="UPDATE classicmodels.coffees SET SUP_ID=? , Price = ? ,Sales = ?, Total = ?  WHERE COF_NAME = ?";
		   	
		   try {
		        PreparedStatement st= cn.prepareStatement(sql);
		        st.setInt(1, c.getSupId());		        
		        st.setDouble(2, c.getPrice());
		        st.setInt(3, c.getSales());
		        st.setInt(4, c.getTotal());
		        st.setString(5, name);		        
		        int rs=st.executeUpdate();
		        cn.close();
		        if(rs>0)
		        	  return true;
		        
		   }catch(Exception ex) {
			   System.out.println("Update Coffee error "+ex.getMessage());
		   }
		   return false;
	   }
	public boolean add(Coffee s) {
		   Connection cn=createConnection();
		   String sql="INSERT INTO classicmodels.coffees(COF_NAME,SUP_ID,Price,Sales,Total)VALUES(?,?,?,?,?)";
		   try {
		        PreparedStatement st= cn.prepareStatement(sql);

		        st.setString(1, s.getCofName());
		        st.setInt(2, s.getSupId());
		        st.setDouble(3, s.getPrice());
		        st.setInt(4, s.getSales());
		        st.setInt(5, s.getTotal());
		        
		        int rs=st.executeUpdate();
		        cn.close();
		        if(rs>0)
		        	  return true;
		        
		   }catch(Exception ex) {
			   System.out.println("add Coffee error "+ex.getMessage());
		   }
		   return false;
	}
	
	
	public List<Coffee> getAll() {
		List<Coffee> temp = new ArrayList<>();
		Connection cn = createConnection();
		String sql = "select * from classicmodels.Coffees";
		try {
			Statement st = cn.createStatement();					
			ResultSet rs = st.executeQuery(sql);
			while (rs.next()) {
				String cfname = rs.getString("COF_NAME");
				int sid = rs.getInt("SUP_ID");
				double price = rs.getDouble("Price");
				int sales = rs.getInt("SALES");
				int total = rs.getInt("TOTAL");
				Coffee c1 = new Coffee(cfname, sid, price, sales, total);
				temp.add(c1);
			}
			cn.close();

		} catch (Exception ex) {
			System.out.println("Stored Procedure Error " + ex.getMessage());
		}

		return temp;
	}

	public List<Coffee> execSupplierCoffee(String spName) {
		List<Coffee> temp = new ArrayList<>();
		Connection cn = createConnection();
		String sql = "call classicmodels.spSupplierCoffee(?)";
		try {
			CallableStatement st = cn.prepareCall(sql);
			st.setString(1, spName);			
			ResultSet rs = st.executeQuery();
			while (rs.next()) {
				String cfname = rs.getString("COF_NAME");
				int sid = rs.getInt("SUP_ID");
				double price = rs.getDouble("Price");
				int sales = rs.getInt("SALES");
				int total = rs.getInt("TOTAL");
				Coffee c1 = new Coffee(cfname, sid, price, sales, total);
				temp.add(c1);
			}
			cn.close();

		} catch (Exception ex) {
			System.out.println("Stored Procedure Error " + ex.getMessage());
		}

		return temp;
	}
}
