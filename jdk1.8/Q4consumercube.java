/*Question 4. Write a Consumer<Integer> to print the cube of a number.*/
import java.util.function.*;
class Q4consumercube
{
	public static void main(String x[])
	{
		Consumer<Integer> c=(Integer n)-> System.out.println("cube "+(n*n*n));	
		c.accept(3);
	}
}
