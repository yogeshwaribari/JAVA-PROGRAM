/*Q4. Search an Element
Problem Statement: Given an ArrayList and a search element, determine whether the element exists. If found, 
display its first index.
Input:
10 20 30 40 30
Search: 30
Output:
Element Found
Index: 2
*/
package BasicCollection;
import java.util.*;
public class SearchEle {

	public static void main(String[] args) {
		Scanner xyz=new Scanner(System.in);
		ArrayList<Integer> al=new ArrayList<Integer>();
		al.add(10);
		al.add(20);
		al.add(30);
		al.add(40);
		al.add(30);
		
		System.out.println("Enter Search element");
		int skey=xyz.nextInt();
		//boolean flag=false;
		
		for(Integer val:al)
		{
			if(val==skey)
			{
				//flag=true;
				System.out.println("Element found");
				System.out.println("Index :"+al.indexOf(skey));
				break;
			}
		}
		
		

	}

}
