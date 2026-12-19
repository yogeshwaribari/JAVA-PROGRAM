/*Q6. Reverse Collection Elements
Problem Statement: Given a Vector of integers, reverse the elements without creating another collection.
Input:
10 20 30 40 50
Output:
50 40 30 20 10
*/
package BasicCollection;
import java.util.*;

public class Reverse {

	public static void main(String[] args) {
		ArrayList<Integer> al=new ArrayList<Integer>();
		al.add(10);
		al.add(20);
		al.add(30);
		al.add(40);
		al.add(50);
		
		for(int i=al.size()-1;i>=0;i--)
		{
			System.out.print(al.get(i)+" ");
		}
		

	}

}
