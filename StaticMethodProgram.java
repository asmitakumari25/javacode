package module1Program;

public class StaticMethodProgram 
{	
	static void add() 
	{
		int a=100;
		int b=400;
		int s=(a+b);
		System.out.println(s);
		
	}
	static void sub() 
	{	add();
		System.out.println("Substraction");
	}

	public static void main(String[] args)
	{
		add();
		sub();
		

	}

}
