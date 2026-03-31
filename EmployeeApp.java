/*  
Q4.  Write a java program to create pojo class name as Employee with the following properties as 
id, name, email, salary to perform. 
  Case 1: Add 5 Records Of Employee. 
  Case 2: Display All Employee Details. 
  Case 3: Update Employee Record By Name. 
  Case 4: Delete Employee Record By salary. 
  Case 5: Search Employee Record By Id.  */
import java.util.*;
class Pojoclass
{
     private int id;
     private String name;
     private int salary;
     private String email;

     Pojoclass(int id,String name,int salary,String email)
     { 
          this.id=id;
          this.email=email;
          this.name=name;
          this.salary=salary;
     }
     public int getId(){return id;}
     public String getName(){return name;}
     public int getSalary(){return salary;}
     public String getEmail(){return email;}

     public String toString(){  return "Id "+id+" Name "+name+" Salary "+salary+" Email "+email; }
}
public class EmployeeApp
{
     public static void main(String args[])
     {
        Scanner sc=new Scanner(System.in);
        Pojoclass p[]=new Pojoclass[2];

  do{
         System.out.println(" Case 1: Add 5 Records Of Employee.");
         System.out.println(" Case 2: Display All Employee Details.");
         System.out.println(" Case 3: Update Employee Record By Name. ");
         System.out.println(" Case 4: Delete Employee Record By salary.");
         System.out.println(" Case 5: Search Employee Record By Id.");
        int choice=sc.nextInt();
    switch(choice)
    {

        case 1:  for(int i=0;i<p.length;i++)
                 {
                    System.out.println("enret id");
                    int id=sc.nextInt();
                    sc.nextLine();
                    System.out.println("enret name");
                    String name=sc.nextLine();
                    System.out.println("enret salary");
                    int salary=sc.nextInt();
                    sc.nextLine();
                    System.out.println("enret email");
                    String email=sc.nextLine();
        
                     p[i]=new Pojoclass(id,name,salary,email);
                  }
                  break;

        case 2:   for(int i=0;i<p.length;i++)
                  {
                     
                      System.out.println("  "+p[i].toString());
                  }   
                  break;

        case 3: 
                sc.nextLine();
                System.out.println("enter Employee Name");
                 String n=sc.nextLine();
                for(int i=0;i<p.length;i++)
                 {
                    if(p[i].getName().equals(n))
                    {
                    System.out.println("tumachi value update zala kara ");
                    System.out.println("enret id");
                    int eid=sc.nextInt();
                    sc.nextLine();
                    System.out.println("enret name");
                    String ename=sc.nextLine();
                    System.out.println("enret salary");
                    int esalary=sc.nextInt();
                    sc.nextLine();
                    System.out.println("enret email");
                    String eemail=sc.nextLine();
        
                     p[i]=new Pojoclass(eid,ename,esalary,eemail);  }
                 }
                 System.out.println("tumachi value update zala ahe ");
                 break;
       case 4:
                 System.out.println("delete record from salary");
                 int salary=sc.nextInt();
                 for(int i=0;i<p.length;i++)
                 {
                     if(p[i].getId()==salary)
                     {
                        p[i]=new Pojoclass(0,"0",0,"0");
                     }
                 }
                 break;
       case 5:
                 System.out.println("serach record from id");
                 int id=sc.nextInt();
                 for(int i=0;i<p.length;i++)
                 {
                     if(p[i].getId()==id)
                     {
                          System.out.println("  "+p[i].toString());
                     }
                 }
                 break;
       default :
                   System.out.println("wrong choice");
     }
              
       }while(true);
     }
}























     