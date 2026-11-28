/*7.Check whether a number is greater than 50 using Predicate.*/
import java.util.function.*;
class Q7predicategreater
{
	public static void main(String x[])
	{
	Predicate<Integer> p=n->
	{
		return n>50;
	};
	boolean r=p.test(90);
	
	if(r)
	{
		System.out.println("number is greater than 50");
	}
	else
	{
		System.out.println("number is not greater than 50");
	}
	}
}