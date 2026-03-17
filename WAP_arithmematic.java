package module1Program;

import java.util.Scanner;

public class WAP_arithmematic 
{	static void add()
	{
		int a=90;
		int b=200;
		int sum=a+b;
		System.out.println(sum);
	}
	static Scanner s1= new Scanner(System.in);
	 void Sub() 
	 {
		 System.out.println("enter the 1st no:-");
		 int c= s1.nextInt();
		 System.out.println("enter the 2nd no:-");
		 int d=s1.nextInt();
		 
		int sub=d-c;
		System.out.println(sub);
		
		 
	 }
	 
	 static void Mul() 
	 {	 
	 System.out.println("enter the 1st no:-");
	 int c= s1.nextInt();
	 System.out.println("enter the 2nd no:-");
	 int d= s1.nextInt();
	 double mul=c*d;
	 System.out.println(mul);
	 
	 }
	  static void div() 
	  {
		  int a=40;
		  int b=0;
		  int div=a/b;
		  System.out.println(div);
	  }
	   void Mod() 
	  {
		  int a=40;
		  int b=2;
		  int mod=a%b;
		  System.out.println(mod);
	  }
	  


	public static void main(String[] args) 
	{
		add();
		WAP_arithmematic n1=new WAP_arithmematic();
		n1.Sub();
		Mul();
		div();
		n1.Mod();
		
		

	}

}
