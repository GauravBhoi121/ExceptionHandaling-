/* Q7. Problem Statement: 
Create an abstract class Student with attributes roll number, name, and an array of marks (5 
subjects). 
Create an interface ResultOperations with methods calculateTotal(), calculatePercentage(), and 
assignGrade(). 
• Implement UGStudent and PGStudent classes with grading rules: 
o UG: Pass if percentage ≥ 40% 
o PG: Pass if percentage ≥ 50% 
Additional Requirements: 
1. Store details for N students in an array. 
2. Display: 
o List of passed and failed students separately. 
o Top 3 students by percentage. 
o Average marks in each subject. 
Explanation: 
Covers abstraction for common structure, interface for calculations, array processing for N 
students, sorting for top students, and subject-wise aggregation.    */
import java.util.*;
abstract class Student
{
      int roll;
      String name;
      int marks[]=new marks[5];
      int total;
      String percentage;
      String gread;
      Boolean pass;
public Student(int roll,String name,int marks[])
     { 
          this.roll=roll;
          this.name=name;
          this.marks=marks;
     }
    abstract void display();
}
interface ResultOperation
{
    void calculateTotal();
    void calculateparcentage();
    void calculateGread();
}
class UGStudent extends Student implements ResultOperation
{
   public UGStudent(int roll,String name,int marks[])
   {
         super(roll,name,marks);
   }
   public void calculateTotal(){ total=0; for(int m:marks)total+=m; }
   public void calculatepercentage(){percentage=0;  percentage=total/5.0;}
   public void calculateGread()
   {
        pass=(percentage>=40);
        if(percentage>=75) gread="A";
        else if(percentage>=60) gread="B";
        else if(percentage>=40) gread="C";
        else gread="F";
    }
    void display(){System.out.println("Roll "+roll+" name "+percentage+" gread "+gread+" "+pass);}
}
class PGStudent extends Student implements ResultOperation
{
   public PGStudent(int roll,String name,int marks[])
   {
         super(roll,name,marks);
   }
   public void calculateTotal(){ total=0; for(int m:marks) total+=m; }
   public void calculatepercentage(){percentage=total/5.0;}
   public void calculateGread()
   {
        pass=(percentage>=50);
        if(percentage>=85) gread="A";
        else if(percentage>=70) gread="B";
        else if(percentage>=50) gread="C";
        else gread="F";
    }
    void display(){System.out.println("Roll "+roll+" name "+percentage+" gread "+gread+" "+pass);}
}
public class CalculateStudentMarksApp
{
   public static void main(String args[])
   {
       Scanner sc=new Scanner(System.in);
       System.out.println("Enter the how many Student you have to enter");
       int n=sc.nextInt();
       Student s[]=new Student[n];
     
       for(int i=0;i<s.length;i++)
       {
             System.out.println("Roll NO");
             int roll=sc.nextInt();
             sc.nextLine();
             System.out.println("Enter the Student Name");
             String name=sc.nextInt();
             System.out.println("Enter The 5 Sub Marks");
             int marks[]=new int[5];
             for(int j=0;j<marks.length;j++)
             {
                 marks[i]=sc.nextInt();
             }
             sc.nextLine();
             System.out.println("Enter the UG or PG Student");
             String upg=sc.nextLine();
             if(upg.equls("ug"))
             {
               s[i]=new UGStudent(roll,name,marks);
             }
             else if(upg.equals("pg"))
             {
                 s[i]=new PGStudent(roll,name,marks);
             }
    ResultOperation r = (ResultOperation) s[i];
            r.calculateTotal();
            r.calculatePercentage();
            r.assignGrade();
        }
     }
}
             















     