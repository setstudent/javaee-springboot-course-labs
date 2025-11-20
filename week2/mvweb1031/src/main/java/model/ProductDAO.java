package model;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.*;

import javax.servlet.ServletContext;
import java.sql.*;
public class ProductDAO {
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
	public List<Product>  readDBTable(){
		List<Product> catalog = new ArrayList<>();
		Connection cn=createConnection();
		String sql="select ProductCode as code , buyPrice as price , quantityInStock as quantity , "
				+ " productDescription as description from classicmodels.Products";
		try {
			Statement st = cn.createStatement();					
			ResultSet rs = st.executeQuery(sql);
			while (rs.next()) {
				String code = rs.getString("code");
				String price  = rs.getString("price");
				int qty = rs.getInt("quantity");
				String desc = rs.getString("description");				
				Product c1 = new Product(code, price, qty, desc);
				catalog.add(c1);
			}
			cn.close();
		} catch (Exception ex) {
			System.out.println("Stored Procedure Error " + ex.getMessage());
		}

		
		return catalog;
	}
	
	public List<Product> readFile(ServletContext context) {
		List<Product> catalog = new ArrayList<>();
		String catalogFileName = context.getInitParameter("catalogFileName");
		InputStream is = null;
		BufferedReader catReader = null;
		try {
			is = context.getResourceAsStream(catalogFileName);
			catReader = new BufferedReader(new InputStreamReader(is, "UTF-8"));
			String ProductString;
			while ((ProductString = catReader.readLine()) != null) {
				StringTokenizer tokens = new StringTokenizer(ProductString, "|");
				String code = tokens.nextToken();
				String price = tokens.nextToken();
				String quantityStr = tokens.nextToken();
				int quantity = Integer.parseInt(quantityStr);
				String description = tokens.nextToken();
				Product p = new Product(code, price, quantity, description);
				catalog.add(p);
			}
			// context.setAttribute("catalog", catalog);
			// context.log("The product list was initialized.");
		} catch (Exception e) {
			context.log("Parsing catalog.txt error!" + e.getMessage());
		} finally {
			if (is != null) {
				try {
					is.close();
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		}
		return catalog;
	}
}
