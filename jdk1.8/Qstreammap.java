/*square map()*/
import java.util.*;
import java.util.stream.*;
class Qstreammap
{
	public static void main(String x[])
	{
		/*
		List <Integer> l=Arrays.asList(2,3,4,5);
		Stream <Integer> s1=l.stream();
		Stream <Integer> s2=s1.map(val->val*val);
		s2.forEach(val-> System.out.println(val));
		*/
		
		Arrays.asList(2,3,4,5).stream().map(val->val*val)
		.forEach(val-> System.out.println(val));
	}
}