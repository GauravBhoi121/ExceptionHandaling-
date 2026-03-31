import java.util.*;
class UsingThisClass implements Runnable
{
     public void run()
     {
     }
}
class JoinMethodApp extends Thread
{
  
    public void run()
    {
     try{
         join(1000);
        for(int i=0;i<10;i++)
        {
           System.out.println("join Method "+i);
                    
        }
  
    } 
     catch(Exception x)
    {
         System.out.println("Exception is "+x);
   }
 }  
}
class WaitMethod extends Thread
{
    public void run()
    {
       try{
            
        for(int i=0;i<10;i++)
        {
           System.out.println("wait Method "+i);
        }
      }
    catch(Exception x)
    {
         System.out.println("Exception is "+x);
    }
  }
}
class SleepMethod extends Thread
{
    public void run()
    {
      try{
          sleep(1000);
        for(int i=0;i<10;i++)
        {
           System.out.println("sleep Method "+i);
        }
     }
    catch(Exception x)
    {
         System.out.println("Exception is "+x);
     }
    }
}
class NotifyANDNotifyAll extends Thread
{
    public void run()
    {
      try{
           notify();
         }
       catch(Exception x)
       {
         System.out.println("Exception is "+x);
       }

    }

}
public class AllThreadMethodInOne
{
     public static void main(String args[])throws Exception
     {
          Scanner sc=new Scanner(System.in);
          UsingThisClass c=new UsingThisClass();
          JoinMethodApp j=new JoinMethodApp();   NotifyANDNotifyAll na=new NotifyANDNotifyAll();
          WaitMethod wm=new WaitMethod();        SleepMethod sm=new SleepMethod();
          
          j.start(); na.start();   wm.start();  sm.start();
       
          
     }
}