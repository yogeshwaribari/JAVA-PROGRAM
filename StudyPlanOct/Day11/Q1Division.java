/*1. Write a Java program that accepts two integers from the user and performs division. 
Handle InputMismatchException, ArithmeticException, and other unexpected exceptions using 
separate catch blocks. Use a finally block to print "Execution Completed". 
Demonstrate the execution order when invalid input or division by zero occurs. */

import java.util.*;
class Q1Division
{
	public static void main(String x[])
	{
		Scanner xyz=new Scanner(System.in);
		System.out.println("Enter two numbers");
		try{
			int a=xyz.nextInt();
			int b=xyz.nextInt();
			int c=a/b;
			System.out.println("Result = "+c);
			
		}
		catch(InputMismatchException e)
		{
			System.out.println("Input not match");
		}
		catch(ArithmeticException e)
		{
			System.out.println("Not Divisible by zero");
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
		finally
		{
			System.out.println("Execution Completed");
		}
		
	}
}