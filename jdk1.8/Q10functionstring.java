/*10. Write a Function to convert a String into its length.*/
import java.util.function.*;
class Q10functionstring
{
	public static void main(String x[])
	{
		Function <String,Integer> f=str->str.length();
		int r=f.apply("Java");
		System.out.println("Length is "+r);
		
	}
}