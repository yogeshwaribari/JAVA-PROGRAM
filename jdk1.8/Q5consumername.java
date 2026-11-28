/*Question 5. Create a Consumer<String> to print a student's name.*/
import java.util.function.*;
class Q5consumername
{
	public static void main(String x[])
	{
		Consumer<String> c=name-> System.out.println(name);
		c.accept("Yogeshwari");
	}
}