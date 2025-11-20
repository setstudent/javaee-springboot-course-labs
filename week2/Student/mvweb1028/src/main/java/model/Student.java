package model;

public class Student {
    int sid;
    String name;
    String classYear;
    double grade;
    public Student() {}
	public Student(int sid, String name, String classYear, double grade) {		
		this.sid = sid;
		this.name = name;
		this.classYear = classYear;
		this.grade = grade;
	}
	public int getSid() {
		return sid;
	}
	public void setSid(int sid) {
		this.sid = sid;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getClassYear() {
		return classYear;
	}
	public void setClassYear(String classYear) {
		this.classYear = classYear;
	}
	public double getGrade() {
		return grade;
	}
	public void setGrade(double grade) {
		this.grade = grade;
	}
	@Override
	public String toString() {
		return "Student [sid=" + sid + ", name=" + name + ", classYear=" + classYear + ", grade=" + grade + "]";
	}
	
	
    
}
