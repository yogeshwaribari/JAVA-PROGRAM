/*8.Check whether a number is positive AND even using and().*/
import java.util.function.*;
class Q8predicateAnd
{
	public static void main(String x[])
	{
		Predicate<Integer> p1=n->n>0;
		Predicate<Integer> p2=n->n%2==0;
		
		Predicate<Integer> p3=p2.and(p1);
		
		System.out.println(p3.test(23));
		
	}
}
