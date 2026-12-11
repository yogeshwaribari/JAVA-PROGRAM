/*2. Write a Java program using nested try-catch blocks to access an array element, 
divide two numbers, and convert a string into an integer. Handle exceptions at appropriate 
levels and include finally blocks in both inner and outer try-catch structures. Demonstrate 
which blocks execute for different exceptions. */
import java.util.*;
class Q2Nestedtrycatch
{
	public static void main(String x[])
	{
		Scanner xyz=new Scanner(System.in);
		
		try{
			int a[]={10,20,30,40,50};
			System.out.println("Enter Index ");
			int inx=xyz.nextInt();
			System.out.println(a[inx]);
			
			try{
				System.out.println("Enter Two Numbers");
				int n1=xyz.nextInt();
				int n2=xyz.nextInt();
				int c=n1/n2;
				System.out.println("Result = "+c);
				
				try{
					System.out.println("Enter String");
					String s=xyz.next();
					int num=Integer.parseInt(s);
					System.out.println("Result "+num);
				}
				catch(NumberFormatException e)
				{
					System.out.println("Invalid number");
				}
				finally
				{
					System.out.println("Inner Finally");
				}
			}
			catch(ArithmeticException e)
			{
				System.out.println("Not Divisible by zero");
			}
		}
		catch(ArrayIndexOutOfBoundsException e)
		{
			System.out.println("Array index out of bound");
		}
		finally
		{
			System.out.println("Outer Finally");
		}
	}
}

