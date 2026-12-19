/*Q8. Move All Zeros to the End
Problem Statement: Given an ArrayList, move all zero elements to the end without changing the relative order of non-zero elements.
Input:
0 10 0 20 30 0 40
Output:
10 20 30 40 0 0 0
*/
package BasicCollection;
import java.util.*;

public class MoveZero {

	public static void main(String x[])
	{
		ArrayList<Integer> al=new ArrayList<Integer>();
		al.add(0);
		al.add(10);
		al.add(0);
		al.add(20);
		al.add(30);
		al.add(0);
		al.add(40);
		
		ArrayList<Integer> a2=new ArrayList<Integer>();
		for(Integer val:al)
		{
			if(val!=0)
			{
				a2.add(val);
			}
		}
		for(Integer val:al)
		{
			if(val==0)
			{
				a2.add(val);
			}
		}
		System.out.println(a2);
	}
}
