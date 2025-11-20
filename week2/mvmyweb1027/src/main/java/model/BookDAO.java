package model;
import java.util.*;
public class BookDAO {
   static List<Book> data=new ArrayList<>();
   public BookDAO() {
	   data.add(new Book("Java","Author A",600));
	   data.add(new Book("Python","Author B",500));
	   data.add(new Book("C#","Author C",700));
   }
   public List<Book> getAll(){
	   return data;
   }
   public boolean add(Book b) {
	   return data.add(b);
   }
   public boolean update(String n,Book b) {
	   Book found=data.stream().filter(x->x.getName().equalsIgnoreCase(n)).findAny().orElse(null);
	   if(found==null)
		   return false;
	   else {
		   found.setAuthor(b.getAuthor());
		   found.setPrice(b.getPrice());
		   return true;
	   }
   }
   public boolean delete(String n) {
	   Book found=data.stream().filter(x->x.getName().equalsIgnoreCase(n)).findAny().orElse(null);
	   if(found==null)
		   return false;
	   else {
		   return data.remove(found);
	   }
	
   }
}
