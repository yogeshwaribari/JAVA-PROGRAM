/*4. Create a custom checked exception named UnderAgeException by extending Exception. 
Develop a voting application that accepts a user's age and throws UnderAgeException if the age 
is below 18. Handle invalid numeric input separately and display appropriate messages for eligible
and ineligible voters. */
import java.util.*;

class UnderAgeException extends Exception
{
	UnderAgeException(String msg)
	{
		super(msg);
	}
}
class Q4Age 
{
	public static void main(String x[]) 
	{
		Scanner xyz=new Scanner(System.in);
		int age=xyz.nextInt();
		
		try
		{
			if(age<18)
			{
				throw new UnderAgeException("ineligible voter");
			}
			else
			{
				System.out.println("Eligible voter");
			}
		}
		catch(UnderAgeException e)
		{
			System.out.println(e.getMessage());
		}
	}
}