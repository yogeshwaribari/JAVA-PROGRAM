/*List numbers sort print.*/
import java.util.*;
import java.util.stream.*;
class QSortstream
{
	public static void main(String x[])
	{
		/*
		List<Integer> l=Arrays.asList(8,6,1,7,4);
		Stream<Integer> s1=l.stream();
		Stream<Integer> s2=s1.sorted();
		s2.forEach(val-> System.out.print(val+" "));
		*/
		
		Arrays.asList(8,6,1,7,4).stream().sorted().forEach(val-> System.out.print(val+" "));
	}
}