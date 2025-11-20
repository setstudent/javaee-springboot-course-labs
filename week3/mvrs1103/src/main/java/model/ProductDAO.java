package model;
import java.util.*;

public class ProductDAO {
	
	static List<Product> data=new ArrayList<>();
	static {
		data.add(new Product(1,"Apple","From Canada",50.0,100));
		data.add(new Product(2,"Grape","From Taiwan",80.0,150));
		data.add(new Product(3,"Lime","From USA",60.0,200));
	}
	public List<Product> getAllProducts(){
		return data;
	}
	public Optional<Product> getProductById(int id){
		return data.stream().filter(p->p.getId()==id).findFirst();		
	}
	public Product addProduct(Product product) {
		boolean b=data.add(product);
		if(b)
			return product;
		else {
			return null;
		}
	}
	public boolean updateProduct(int id, Product updatedProduct) {
		Product x=data.stream().filter(p->p.getId()==id).findFirst().orElse(null);
		if(x==null)
			return false;
		else {
			x.setDescription(updatedProduct.getDescription());
			x.setName(updatedProduct.getName());
			x.setPrice(updatedProduct.getPrice());
			x.setStock(updatedProduct.getStock());
			return true;
		}
	}
	public boolean deleteProduct(int id) {
		Product x=data.stream().filter(p->p.getId()==id).findFirst().orElse(null);
		if(x==null) {
			return false;
		}else {
			data.remove(x);
			return true;
		}
	}
}
