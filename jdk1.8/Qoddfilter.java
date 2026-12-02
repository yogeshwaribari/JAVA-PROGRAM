/*odd numbers filter()*/
import java.util.*;
import java.util.stream.*;
import java.util.function.*;
class Qoddfilter
{
	public static void main(String x[])
	{
		/*
		List<Integer> l=Arrays.asList(2,3,4,5,6,7);
		Stream <Integer> s1=l.stream();
		Predicate <Integer> p=val->val%2!=0;
		Stream <Integer> s2=s1.filter(p);
		s2.forEach(val -> System.out.println(val));
		*/

		Arrays.asList(2,3,4,5,6,7).stream().filter(val->val%2!=0).forEach(val -> System.out.println(val));
	}
}