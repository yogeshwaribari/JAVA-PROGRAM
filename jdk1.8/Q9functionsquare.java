/*9. Write a Function to calculate the square of a number.*/
import java.util.function.*;
class Q9functionsquare
{
	public static void main(String x[])
	{
		Function <Integer,Integer> f=val->val*val;
		//int r=f.apply(5);
		System.out.println("square is "+f.apply(5));
		
	}
}