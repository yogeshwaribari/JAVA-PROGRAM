/*Q3. Count Even and Odd Numbers
Problem Statement: Given a Vector of integers, count how many elements are even and how many are odd.
Input:
10 15 20 25 30 35 40
Output:
Even Count: 4
Odd Count: 3
*/
package BasicCollection;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.Vector;

public class EvenOdd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner xyz=new Scanner(System.in);
		Vector<Integer> v=new Vector<Integer>();
		v.add(10);
		v.add(15);
		v.add(20);
		v.add(25);
		v.add(30);
		v.add(35);
		v.add(40);
		
		int ecnt=0;
		int ocnt=0;
		
		for(Integer val:v)
		{
			if(val%2==0)
			{
				ecnt++;
			}
			else
			{
				ocnt++;
			}
		}
		System.out.println("Even cnt :"+ecnt);
		System.out.println("Odd cnt :"+ocnt);
		
	}

}
