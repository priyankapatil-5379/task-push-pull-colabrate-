package loop;

import java.util.Scanner;

class Student {
	String name;
	int marks;
	Student() {
		this.name="";
		this.marks=0;
	}
	Student(String name){
		this.name=name;
	}
	Student(String name,int marks){
		this.name=name;
		this.marks=marks;
	}
	
	void evaluateStudent() {
		if (marks>=35) {
			System.out.println("PASS");
		} else {
			System.out.println("FAIL");
		}
		
		if(marks>=75) {
			System.out.println("Distinction");
		} else if(marks>=60) {
			System.out.println("First Class");
		}
		else if(marks>=35) {
			System.out.println("Second Class");
		} else {
			System.out.println("Invalid marks");
		}
	}
	
}
public class StudentReport {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      Scanner sc = new Scanner(System.in);
      
      System.out.println("Enter name");
      String name=sc.nextLine();
      
      System.out.println("1.Java Programming");
      System.out.println("2. Database Systems");
      System.out.println("3. Web Development");
      int ch = sc.nextInt();
      
      switch(ch) {
      case 1 :
    	  System.out.println("Enrolled in Java Programming");
    	  break;
      case 2 :
    	  System.out.println("Enrolled in Java Programming");
    	  break;
      case 3 :
    	  System.out.println("Enrolled in Java Programming");
    	  break;
    	default :
    		 System.out.println("Invalid course selection");
      }
      System.out.println("Enter Marks");
      int marks = sc.nextInt();
      
      Student s = new Student(name,marks);
      s.evaluateStudent();
       
      System.out.println("Default");
      Student s2 = new Student();
      s2.evaluateStudent();
      System.out.println("only name");
      Student s3 = new Student(name);
      s3.evaluateStudent();
	}

}
