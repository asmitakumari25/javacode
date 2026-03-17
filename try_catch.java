package module1Program;

public class try_catch 
{
	public static void main(String[] args) {
		
	
	try
	{
		int num=Integer.parseInt("123");
		System.out.println(num);
		System.out.println("try");
	}
	catch(NumberFormatException e) 
	{
		System.out.println("catch");
	}

}
}
