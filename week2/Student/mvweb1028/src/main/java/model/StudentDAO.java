package model;
import java.util.*;
public class StudentDAO {
   static List<Student> data;
   //C
   public StudentDAO() {
	   data=new ArrayList<>();
	   data.add(new Student(1,"Mary","7年級",4.0));
	   data.add(new Student(2,"George","8年級",4.5));
	   data.add(new Student(3,"John","9年級",4.2));
   }
   //Read
   public List<Student> getAll(){
	   if(data==null) {
		   return new ArrayList<>();
	   }
	   return data;
   }
   
   public boolean add(Student obj){
	   if(data==null) {
		   data= new ArrayList<>();		  
	   }	   
	   return data.add(obj);
   }
   public Student findById(int id) {
	   return data.stream().filter(s->s.getSid()==id).findAny().orElse(null);
   }
   //U
   public boolean update(int id,Student obj) {
	   Student found=data.stream().filter(s->s.getSid()==id).findAny().orElse(null);
	   if(found==null)
		   return false;
	   found.setGrade(obj.getGrade());
	   found.setClassYear(obj.getClassYear());
	   return true;
   }
   //D
   public boolean delete(int studentId) {
	   Student found=data.stream().filter(s->s.getSid()==studentId).findAny().orElse(null);
	   if(found==null)
		   return false;
	   return data.remove(found);
   }
   
}
