package module1Program;

import java.util.Scanner;

public class For10_student {

	public static void main(String[] args) 
	{ 
		for(int i =1;i<=10;i++) 
		{
			Scanner s1= new Scanner(System.in);
			System.out.println("enter your name:- ");
			 String name=s1.next();
			 System.out.println("enter the radius:-");
			 double r=s1.nextDouble();
			 double Area=Math.PI*r*r;
			 System.out.println("Area of a circle"+Area);
			 
			 
				
			}
			
		}
		

	}


