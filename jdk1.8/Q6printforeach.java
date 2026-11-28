/*Question 6. Create a List of 5 numbers and print all numbers using forEach().

import java.util.function.*;
import java.util.*;
class Q6printforeach
{
	public static void main(String x[])
	{
		List <Integer> l=List.of(10,20,30,40,50);//Arrays.asList()
		Consumer <Integer> c = n -> System.out.println(n);
		
		l.forEach(c);
	}
}*/
/*Question 6. Create a List of 5 numbers and print all numbers using forEach().*/

import java.util.function.*;
import java.util.*;
class Q6printforeach
{
	public static void main(String x[])
	{
		//List <Integer> l=List.of(10,20,30,40,50);//Arrays.asList()
		List.of(10,20,30,40,50).forEach((val) -> System.out.println(val));
		
	}
}