/*duplicate values distinct()*/
import java.util.stream.*;
import java.util.*;
class Qduplicatedatastream
{
	public static void main(String x[])
	{
		/*
		List<Integer> l=Arrays.asList(10,20,10,30,40,50,30);
		Stream <Integer> s1=l.stream();
		Stream <Integer> s2=s1.distinct();
		s2.forEach(val-> System.out.println(val));
		*/
		
		Arrays.asList(10,20,10,30,40,50,30).stream().distinct().
		forEach(val-> System.out.print(val+" "));
		
		
		
	}
}